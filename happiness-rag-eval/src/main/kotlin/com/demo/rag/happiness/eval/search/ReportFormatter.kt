package com.demo.rag.happiness.eval.search

import com.demo.rag.happiness.eval.question.EvalQuestion
import java.util.Locale
import kotlin.time.Duration
import kotlin.time.DurationUnit

data class ScoredQuestion(
    val question: EvalQuestion,
    val outcome: QuestionOutcome,
)

data class QuestionReport(
    val scored: ScoredQuestion,
    val topResults: List<SearchResult>,
    val latency: Duration,
)

data class ProfileReport(
    val profile: String,
    val questions: List<QuestionReport>,
) {
    /** Median, not mean: the first call loads the LLM in memory and takes several seconds on its own. */
    val medianLatency: Duration
        get() = questions.map { it.latency }.sorted()[questions.size / 2]
}

/** Turns results into text lines, shared by the console output and the markdown report. */
class ReportFormatter(
    private val recallK: Int,
) {
    fun questionBlock(report: QuestionReport): List<String> {
        val question = report.scored.question
        val header =
            listOf(
                "${question.id} ${verdictOf(report.scored.outcome)}",
                "   Q : ${question.question}",
                "   attendu : ${expectedLabel(question) ?: "aucune réponse dans les documents"}",
            )
        val results =
            report.topResults.mapIndexed { index, result ->
                val marker =
                    if (question.needs
                            .orEmpty()
                            .flatten()
                            .contains(result.key)
                    ) {
                        "◀"
                    } else {
                        ""
                    }
                "   ${index + 1}. ${formatScore(result.score)}  ${formatDistance(result.distance)}  ${result.key} $marker".trimEnd()
            }
        return header + RESULTS_COLUMNS + results
    }

    /** "a | b": either one is enough. "a + b": both are needed. */
    private fun expectedLabel(question: EvalQuestion): String? = question.needs?.joinToString(" + ") { it.joinToString(" | ") }

    /** The totals, then which questions failed. */
    fun summaryBlock(reports: List<ProfileReport>): List<String> {
        val nameWidth = nameWidthOf(reports)
        val excluded = reports.first().questions.filter { it.scored.outcome == QuestionOutcome.NoExpectedAnswer }
        return totalsBlock(reports) +
            "" +
            "Ratées (hors top $recallK)" +
            reports.map { it.profile.padEnd(nameWidth) + idsOf(it.questions.filter(::isMissed)) } +
            "" +
            "Exclues (pas de réponse attendue) : ${idsOf(excluded)}"
    }

    /** One line per profile: every profile answered the same questions, so the lines compare directly. */
    fun totalsBlock(reports: List<ProfileReport>): List<String> {
        val nameWidth = nameWidthOf(reports)
        return listOf("══════════ Résultats ══════════") +
            comparisonLine("profil".padEnd(nameWidth), "Recall@$recallK", "MRR", "latence médiane") +
            reports.map { scoreLine(it, nameWidth) }
    }

    private fun nameWidthOf(reports: List<ProfileReport>): Int = reports.maxOf { it.profile.length } + 2

    private fun scoreLine(
        report: ProfileReport,
        nameWidth: Int,
    ): String {
        val outcomes = report.questions.map { it.scored.outcome }
        val recall = Scorer.recallAt(recallK, outcomes)
        return comparisonLine(
            report.profile.padEnd(nameWidth),
            "${recall.hits}/${recall.total} (${percentOf(recall)} %)",
            String.format(Locale.ROOT, "%.3f", Scorer.meanReciprocalRank(outcomes)),
            String.format(Locale.ROOT, "%.2f s", report.medianLatency.toDouble(DurationUnit.SECONDS)),
        )
    }

    private fun comparisonLine(
        name: String,
        recall: String,
        mrr: String,
        latency: String,
    ): String = name + recall.padEnd(15) + mrr.padEnd(7) + latency

    private fun verdictOf(outcome: QuestionOutcome): String =
        when (outcome) {
            is QuestionOutcome.Found ->
                if (outcome.rank <= recallK) "✅ rang ${outcome.rank}" else "❌ rang ${outcome.rank} (hors top $recallK)"
            QuestionOutcome.NotFound -> "❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)"
            QuestionOutcome.NoExpectedAnswer -> "— exclue (pas de réponse attendue)"
        }

    private fun isMissed(report: QuestionReport): Boolean {
        val outcome = report.scored.outcome
        return outcome == QuestionOutcome.NotFound || (outcome is QuestionOutcome.Found && outcome.rank > recallK)
    }

    private fun idsOf(reports: List<QuestionReport>): String =
        if (reports.isEmpty()) "aucune" else reports.joinToString { it.scored.question.id }

    private fun percentOf(recall: Recall): Int = if (recall.total == 0) 0 else recall.hits * 100 / recall.total

    private fun formatDistance(distance: Double?): String =
        if (distance == null) "—".padEnd(5) else String.format(Locale.ROOT, "%.3f", distance)

    private fun formatScore(score: Double?): String = if (score == null) "—".padEnd(6) else String.format(Locale.ROOT, "%.4f", score)

    private companion object {
        const val RESULTS_COLUMNS = "      score   dist."
    }
}
