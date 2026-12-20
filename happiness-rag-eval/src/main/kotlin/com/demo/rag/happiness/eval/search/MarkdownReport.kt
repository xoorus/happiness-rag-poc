package com.demo.rag.happiness.eval.search

import com.demo.rag.happiness.eval.report.CommitInfo
import com.demo.rag.happiness.eval.report.RunHeader

/** Builds results/actual.md: header, previous summary, current summary, then the per-question details. */
class MarkdownReport(
    private val formatter: ReportFormatter,
) {
    fun render(
        header: RunHeader,
        previousSummary: List<String>?,
        reports: List<ProfileReport>,
    ): String =
        buildString {
            appendLine("- Commit : ${commitLabel(header.commit)}")
            appendLine("- Date : ${header.commit.date}")
            appendLine("- Modèle : ${header.embeddingModel}")
            appendLine("- Questions : ${header.questionsFileName}")
            appendLine("- Commentaires : TODO")
            appendLine()
            appendLine(PREVIOUS_RESULTS_TITLE)
            appendCodeBlock(previousSummary ?: listOf("Aucun (premier run)"))
            appendLine()
            appendLine(RESULTS_TITLE)
            appendCodeBlock(formatter.summaryBlock(reports))
            appendLine()
            appendLine(DETAILS_TITLE)
            reports.forEach { report ->
                appendLine()
                appendLine("### ${report.profile}")
                appendCodeBlock(report.questions.flatMap { formatter.questionBlock(it) + "" }.dropLast(1))
            }
        }

    private fun commitLabel(commit: CommitInfo): String {
        val label = "${commit.subject} (${commit.hash})"
        return if (commit.hasUncommittedBackendChanges) "$label + modifications non commitées du backend" else label
    }

    private fun StringBuilder.appendCodeBlock(lines: List<String>) {
        appendLine(FENCE)
        lines.forEach { appendLine(it) }
        appendLine(FENCE)
    }

    companion object {
        const val RESULTS_TITLE = "## Résultats"
        const val FENCE = "```"
        private const val PREVIOUS_RESULTS_TITLE = "## Précédents résultats"
        private const val DETAILS_TITLE = "## Détails"
    }
}
