package com.demo.rag.happiness.eval.draft

import com.demo.rag.happiness.eval.backend.BackendClient
import com.demo.rag.happiness.eval.question.EvalQuestion
import com.demo.rag.happiness.eval.report.RunHeader
import java.nio.file.Path
import java.time.Instant
import kotlin.io.path.createDirectories
import kotlin.io.path.writeText
import kotlin.time.Duration.Companion.seconds
import kotlin.time.measureTimedValue
import kotlin.time.toJavaDuration

/**
 * Asks the backend for one draft per question and per search profile, and checks it against the rules.
 * Profiles run one after the other, so that each one has its own time window in Grafana.
 */
class DraftEvaluation(
    private val backendClient: BackendClient,
    private val questions: List<EvalQuestion>,
    private val totalsOnly: Boolean,
) {
    fun run(
        header: RunHeader,
        resultsDir: Path,
    ) {
        println("▶ Réindexation des documents")
        backendClient.reindex()

        println("▶ Relevé au repos : ${IDLE.inWholeSeconds} s sans rien lancer")
        printWindow("repos") { Thread.sleep(IDLE.toJavaDuration()) }

        val results = backendClient.profiles().map { it to draftAll(it) }

        results.forEach { (profile, drafts) ->
            println()
            println("Profil $profile")
            DraftReport.totals(drafts).forEach(::println)
        }

        // Held-out set: no file, so that nothing gets tuned after reading its drafts
        if (totalsOnly) {
            println("▶ Totaux seulement : aucun rapport écrit")
            return
        }
        val report =
            buildString {
                appendLine("- Commit : ${header.commit.subject} (${header.commit.hash})")
                appendLine("- Date : ${header.commit.date}")
                appendLine("- Questions : ${header.questionsFileName}")
                results.forEach { (profile, drafts) ->
                    appendLine()
                    appendLine("## $profile")
                    appendLine()
                    appendLine("```")
                    DraftReport.totals(drafts).forEach { appendLine(it) }
                    appendLine("```")
                    drafts.forEach {
                        appendLine()
                        append(DraftReport.details(it))
                    }
                }
            }
        resultsDir.createDirectories()
        val file = resultsDir.resolve("drafts.md")
        file.writeText(report)
        println("▶ Rapport écrit : $file")
    }

    private fun draftAll(profile: String): List<ScoredDraft> {
        // Not measured: loads the model and creates the metric series of this profile
        println("▶ Profil $profile : appel de chauffe")
        backendClient.draft(questions.first().question, profile, PASSAGES)
        Thread.sleep(SCRAPE_MARGIN.toJavaDuration())

        println("▶ Profil $profile : rédaction de ${questions.size} brouillons")
        return printWindow(profile) {
            val drafts =
                questions.mapIndexed { index, question ->
                    val (draft, latency) = measureTimedValue { backendClient.draft(question.question, profile, PASSAGES) }
                    println("  ${index + 1}/${questions.size}")
                    ScoredDraft(question, draft, DraftRules.check(question, draft), latency)
                }
            Thread.sleep(SCRAPE_MARGIN.toJavaDuration())
            drafts
        }
    }

    /** Runs [block] and prints when it started and ended, with the matching Grafana view. */
    private fun <T> printWindow(
        name: String,
        block: () -> T,
    ): T {
        val start = Instant.now()
        val result = block()
        val end = Instant.now()
        println("⏱ $name : $start → $end")
        println("  $DASHBOARD_URL?from=${start.toEpochMilli()}&to=${end.toEpochMilli()}")
        return result
    }

    private companion object {
        const val PASSAGES = 5
        const val DASHBOARD_URL = "http://localhost:3000/d/rag-inference"
        val IDLE = 60.seconds

        // A few Prometheus scrapes (one every 2 s)
        val SCRAPE_MARGIN = 6.seconds
    }
}
