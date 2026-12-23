package com.demo.rag.happiness.eval.search

import com.demo.rag.happiness.eval.backend.BackendClient
import com.demo.rag.happiness.eval.question.EvalQuestion
import kotlin.time.measureTimedValue

class Evaluation(
    private val backendClient: BackendClient,
    private val questions: List<EvalQuestion>,
    private val formatter: ReportFormatter,
    private val totalsOnly: Boolean,
) {
    fun run(): List<ProfileReport> {
        println("▶ Réindexation des documents")
        backendClient.reindex()

        val reports = backendClient.profiles().map { evaluateProfile(it) }

        println()
        val summary = if (totalsOnly) formatter.totalsBlock(reports) else formatter.summaryBlock(reports)
        summary.forEach(::println)
        return reports
    }

    private fun evaluateProfile(profile: String): ProfileReport {
        println()
        println("▶ Profil $profile : évaluation de ${questions.size} questions")
        return ProfileReport(profile, questions.map { evaluateQuestion(it, profile) })
    }

    private fun evaluateQuestion(
        question: EvalQuestion,
        profile: String,
    ): QuestionReport {
        // Fetch more than RECALL_K to show how far a missed passage landed
        val (results, latency) =
            measureTimedValue {
                backendClient.search(question.question, profile, FETCHED_RESULTS)
            }
        val scored = ScoredQuestion(question, Scorer.outcomeOf(question.needs, results.map { it.key }))
        val report = QuestionReport(scored, results.take(RECALL_K), latency)

        if (!totalsOnly) {
            println()
            formatter.questionBlock(report).forEach(::println)
        }
        return report
    }

    companion object {
        const val RECALL_K = 5

        // The backend's own maximum for `limit`
        private const val FETCHED_RESULTS = 20
    }
}
