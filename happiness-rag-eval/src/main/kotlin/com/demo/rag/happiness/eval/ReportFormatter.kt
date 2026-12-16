package com.demo.rag.happiness.eval

import java.util.Locale

data class ScoredQuestion(val question: EvalQuestion, val outcome: QuestionOutcome)

data class QuestionReport(val scored: ScoredQuestion, val topResults: List<SearchResult>)

/** Turns results into text lines, shared by the console output and the markdown report. */
class ReportFormatter(private val recallK: Int) {

    fun questionBlock(report: QuestionReport): List<String> {
        val question = report.scored.question
        val header = listOf(
            "${question.id} ${verdictOf(report.scored.outcome)}",
            "   Q : ${question.question}",
            "   attendu : ${question.expected ?: "aucune réponse dans les documents"}",
        )
        val results = report.topResults.mapIndexed { index, result ->
            val marker = if (result.key == question.expected) "◀" else ""
            "   ${index + 1}. ${formatScore(result.score)}  ${formatDistance(result.distance)}  ${result.key} $marker".trimEnd()
        }
        return header + RESULTS_COLUMNS + results
    }

    fun summaryBlock(scoredQuestions: List<ScoredQuestion>): List<String> {
        val recall = Scorer.recallAt(recallK, scoredQuestions.map { it.outcome })
        val missed = scoredQuestions.filter { isMissed(it.outcome) }
        val excluded = scoredQuestions.filter { it.outcome == QuestionOutcome.NoExpectedAnswer }
        return listOfNotNull(
            "══════════ Résultats ══════════",
            "Recall@${recall.k} = ${recall.hits}/${recall.total} (${percentOf(recall)} %)",
            idsLine("Ratées (hors top $recallK)", missed),
            idsLine("Exclues (pas de réponse attendue)", excluded),
        )
    }

    private fun verdictOf(outcome: QuestionOutcome): String = when (outcome) {
        is QuestionOutcome.Found ->
            if (outcome.rank <= recallK) "✅ rang ${outcome.rank}" else "❌ rang ${outcome.rank} (hors top $recallK)"
        QuestionOutcome.NotFound -> "❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)"
        QuestionOutcome.NoExpectedAnswer -> "— exclue (pas de réponse attendue)"
    }

    private fun isMissed(outcome: QuestionOutcome): Boolean =
        outcome == QuestionOutcome.NotFound || (outcome is QuestionOutcome.Found && outcome.rank > recallK)

    private fun idsLine(label: String, scoredQuestions: List<ScoredQuestion>): String? =
        if (scoredQuestions.isEmpty()) null else "$label : ${scoredQuestions.joinToString { it.question.id }}"

    private fun percentOf(recall: Recall): Int =
        if (recall.total == 0) 0 else recall.hits * 100 / recall.total

    private fun formatDistance(distance: Double): String = String.format(Locale.ROOT, "%.3f", distance)

    private fun formatScore(score: Double): String = String.format(Locale.ROOT, "%.4f", score)

    private companion object {
        const val RESULTS_COLUMNS = "      score   dist."
    }
}
