package com.demo.rag.happiness.eval.draft

import com.demo.rag.happiness.eval.backend.BackendClient
import com.demo.rag.happiness.eval.question.EvalQuestion
import com.demo.rag.happiness.eval.report.RunHeader
import java.nio.file.Path
import kotlin.io.path.createDirectories
import kotlin.io.path.writeText
import kotlin.time.measureTimedValue

/** Asks the backend for one draft per question and checks it against the rules. */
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

        println("▶ Rédaction de ${questions.size} brouillons (profil $PROFILE)")
        val drafts =
            questions.mapIndexed { index, question ->
                val (draft, latency) = measureTimedValue { backendClient.draft(question.question, PROFILE, PASSAGES) }
                println("  ${index + 1}/${questions.size}")
                ScoredDraft(question, draft, DraftRules.check(question, draft), latency)
            }

        val totals = DraftReport.totals(drafts)
        println()
        totals.forEach(::println)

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
                appendLine()
                appendLine("```")
                totals.forEach { appendLine(it) }
                appendLine("```")
                drafts.forEach {
                    appendLine()
                    append(DraftReport.details(it))
                }
            }
        resultsDir.createDirectories()
        val file = resultsDir.resolve("drafts.md")
        file.writeText(report)
        println("▶ Rapport écrit : $file")
    }

    private companion object {
        const val PROFILE = "baseline"
        const val PASSAGES = 5
    }
}
