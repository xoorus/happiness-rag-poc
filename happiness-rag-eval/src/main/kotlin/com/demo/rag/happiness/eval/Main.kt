package com.demo.rag.happiness.eval

import com.demo.rag.happiness.eval.backend.BackendClient
import com.demo.rag.happiness.eval.backend.DockerStack
import com.demo.rag.happiness.eval.backend.ExternalBackend
import com.demo.rag.happiness.eval.backend.OllamaCheck
import com.demo.rag.happiness.eval.draft.DraftEvaluation
import com.demo.rag.happiness.eval.question.QuestionLoader
import com.demo.rag.happiness.eval.report.GitCommitReader
import com.demo.rag.happiness.eval.report.RunHeader
import com.demo.rag.happiness.eval.search.Evaluation
import com.demo.rag.happiness.eval.search.MarkdownReport
import com.demo.rag.happiness.eval.search.ProfileReport
import com.demo.rag.happiness.eval.search.ReportFormatter
import com.demo.rag.happiness.eval.search.ResultsArchive
import tools.jackson.databind.DeserializationFeature
import tools.jackson.databind.json.JsonMapper
import tools.jackson.dataformat.yaml.YAMLMapper
import tools.jackson.module.kotlin.kotlinModule
import java.net.http.HttpClient
import kotlin.io.path.Path
import kotlin.io.path.name
import kotlin.system.exitProcess

private val OLLAMA_URL = System.getenv("OLLAMA_URL") ?: "http://localhost:11434"
private val EMBEDDING_MODEL = System.getenv("EMBEDDING_MODEL") ?: "embeddinggemma:300m"
private val RESULTS_DIR = Path("../backend/results")
private val REPOSITORY_DIR = Path("..")

fun main(args: Array<String>) {
    val exitCode =
        try {
            runEvaluation(EvalOptions.parse(args))
            0
        } catch (e: InvalidOptionException) {
            System.err.println("✖ ${e.message}")
            2
        } catch (e: PrerequisiteException) {
            System.err.println("✖ ${e.message}")
            1
        } catch (e: BackendCallException) {
            System.err.println("✖ ${e.message}")
            1
        }
    exitProcess(exitCode)
}

private fun runEvaluation(options: EvalOptions) {
    val httpClient = HttpClient.newHttpClient()

    OllamaCheck(OLLAMA_URL, EMBEDDING_MODEL, httpClient).verify()
    val questions = QuestionLoader(yamlMapper()).load(options.questionsFile)
    val header = RunHeader(GitCommitReader(REPOSITORY_DIR).read(), EMBEDDING_MODEL, options.questionsFile.name)
    val formatter = ReportFormatter(Evaluation.RECALL_K)

    val stack = options.externalBackendUrl?.let { ExternalBackend(it) } ?: DockerStack()
    val reports =
        try {
            val backendClient = BackendClient(stack.start(), httpClient, jsonMapper(), options.profiles)
            if (options.drafts) {
                DraftEvaluation(backendClient, questions, options.totalsOnly).run(header, RESULTS_DIR)
                return
            }
            Evaluation(backendClient, questions, formatter, options.totalsOnly).run()
        } finally {
            stack.stop()
        }

    if (options.totalsOnly) {
        println("▶ Totaux seulement : aucun rapport écrit")
    } else {
        writeResults(header, reports, formatter)
    }
}

private fun writeResults(
    header: RunHeader,
    reports: List<ProfileReport>,
    formatter: ReportFormatter,
) {
    val archive = ResultsArchive(RESULTS_DIR)
    val markdown = MarkdownReport(formatter).render(header, archive.previousSummary(), reports)
    val archivedFile = archive.replaceActual(markdown)

    println()
    println("▶ Rapport écrit : ${RESULTS_DIR.resolve("actual.md")}")
    archivedFile?.let { println("  précédent rapport archivé : $it") }
}

private fun jsonMapper() =
    JsonMapper
        .builder()
        .addModule(kotlinModule())
        .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
        .build()

// questions.yaml also holds fields for the generation eval (related, facts, trap) that this eval ignores
internal fun yamlMapper() =
    YAMLMapper
        .builder()
        .addModule(kotlinModule())
        .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
        .enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        .build()
