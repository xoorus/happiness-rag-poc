package com.demo.rag.happiness.eval

import java.util.Locale

data class ScoredQuestion(val question: EvalQuestion, val outcome: QuestionOutcome)

/** Console output: one block per question, then the summary. */
class Reporter(private val recallK: Int) {

    fun printQuestion(scored: ScoredQuestion, topResults: List<SearchResult>) {
        val question = scored.question
        println()
        println("${question.id} ${verdictOf(scored.outcome)}")
        println("   Q : ${question.question}")
        println("   attendu : ${question.expected ?: "aucune réponse dans les documents"}")
        topResults.forEachIndexed { index, result ->
            val marker = if (result.key == question.expected) "◀" else ""
            println("   ${index + 1}. ${formatDistance(result.distance)}  ${result.key} $marker".trimEnd())
        }
    }

    fun printSummary(scoredQuestions: List<ScoredQuestion>) {
        val recall = Scorer.recallAt(recallK, scoredQuestions.map { it.outcome })
        println()
        println("══════════ Résultat ══════════")
        println("Recall@${recall.k} = ${recall.hits}/${recall.total} (${percentOf(recall)} %)")
        printIds("Ratées (hors top $recallK)", scoredQuestions.filter { isMissed(it.outcome) })
        printIds("Exclues (pas de réponse attendue)", scoredQuestions.filter { it.outcome == QuestionOutcome.NoExpectedAnswer })
    }

    private fun verdictOf(outcome: QuestionOutcome): String = when (outcome) {
        is QuestionOutcome.Found ->
            if (outcome.rank <= recallK) "✅ rang ${outcome.rank}" else "❌ rang ${outcome.rank} (hors top $recallK)"
        QuestionOutcome.NotFound -> "❌ introuvable (absente des résultats : recherche ratée ou clé `expected` erronée ?)"
        QuestionOutcome.NoExpectedAnswer -> "— exclue (pas de réponse attendue)"
    }

    private fun isMissed(outcome: QuestionOutcome): Boolean =
        outcome == QuestionOutcome.NotFound || (outcome is QuestionOutcome.Found && outcome.rank > recallK)

    private fun printIds(label: String, scoredQuestions: List<ScoredQuestion>) {
        if (scoredQuestions.isEmpty()) return
        println("$label : ${scoredQuestions.joinToString { it.question.id }}")
    }

    private fun percentOf(recall: Recall): Int =
        if (recall.total == 0) 0 else recall.hits * 100 / recall.total

    private fun formatDistance(distance: Double): String = String.format(Locale.ROOT, "%.3f", distance)
}
