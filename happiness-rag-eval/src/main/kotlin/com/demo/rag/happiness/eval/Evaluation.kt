package com.demo.rag.happiness.eval

class Evaluation(
    private val backendClient: BackendClient,
    private val questions: List<EvalQuestion>,
    private val reporter: Reporter,
) {

    fun run() {
        println("▶ Réindexation des documents")
        backendClient.reindex()

        println("▶ Évaluation de ${questions.size} questions")
        val scoredQuestions = questions.map { evaluate(it) }

        reporter.printSummary(scoredQuestions)
    }

    private fun evaluate(question: EvalQuestion): ScoredQuestion {
        // Fetch more than RECALL_K to show how far a missed passage landed
        val results = backendClient.search(question.question, FETCHED_RESULTS)
        val scored = ScoredQuestion(question, Scorer.outcomeOf(question.expected, results.map { it.key }))
        reporter.printQuestion(scored, results.take(RECALL_K))
        return scored
    }

    companion object {
        const val RECALL_K = 5

        // The backend's own maximum for `limit`
        private const val FETCHED_RESULTS = 20
    }
}
