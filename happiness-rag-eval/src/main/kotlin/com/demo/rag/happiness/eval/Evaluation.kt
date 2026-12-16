package com.demo.rag.happiness.eval

class Evaluation(
    private val backendClient: BackendClient,
    private val questions: List<EvalQuestion>,
    private val formatter: ReportFormatter,
) {

    fun run(): List<QuestionReport> {
        println("▶ Réindexation des documents")
        backendClient.reindex()

        println("▶ Évaluation de ${questions.size} questions")
        val reports = questions.map { evaluate(it) }

        println()
        formatter.summaryBlock(reports.map { it.scored }).forEach(::println)
        return reports
    }

    private fun evaluate(question: EvalQuestion): QuestionReport {
        // Fetch more than RECALL_K to show how far a missed passage landed
        val results = backendClient.search(question.question, FETCHED_RESULTS)
        val scored = ScoredQuestion(question, Scorer.outcomeOf(question.expected, results.map { it.key }))
        val report = QuestionReport(scored, results.take(RECALL_K))

        println()
        formatter.questionBlock(report).forEach(::println)
        return report
    }

    companion object {
        const val RECALL_K = 5

        // The backend's own maximum for `limit`
        private const val FETCHED_RESULTS = 20
    }
}
