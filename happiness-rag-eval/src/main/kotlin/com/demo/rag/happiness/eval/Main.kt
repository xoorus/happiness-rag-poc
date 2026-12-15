package com.demo.rag.happiness.eval

import tools.jackson.databind.DeserializationFeature
import tools.jackson.databind.json.JsonMapper
import tools.jackson.dataformat.yaml.YAMLMapper
import tools.jackson.module.kotlin.kotlinModule
import java.net.http.HttpClient
import kotlin.io.path.Path
import kotlin.system.exitProcess

private val OLLAMA_URL = System.getenv("OLLAMA_URL") ?: "http://localhost:11434"
private val EMBEDDING_MODEL = System.getenv("EMBEDDING_MODEL") ?: "embeddinggemma:300m"
private val QUESTIONS_FILE = Path("data/questions.yaml")

fun main(args: Array<String>) {
    val exitCode = try {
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
    val questions = QuestionLoader(yamlMapper()).load(QUESTIONS_FILE)

    val stack = options.externalBackendUrl?.let { ExternalBackend(it) } ?: DockerStack()
    try {
        val backendClient = BackendClient(stack.start(), httpClient, jsonMapper())
        Evaluation(backendClient, questions, Reporter(Evaluation.RECALL_K)).run()
    } finally {
        stack.stop()
    }
}

private fun jsonMapper() = JsonMapper.builder()
    .addModule(kotlinModule())
    .build()

// questions.yaml also holds fields for the generation eval (related, facts, trap) that this eval ignores
private fun yamlMapper() = YAMLMapper.builder()
    .addModule(kotlinModule())
    .disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES)
    .build()
