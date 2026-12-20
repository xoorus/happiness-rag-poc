package com.demo.rag.happiness.eval.search

import com.demo.rag.happiness.eval.question.EvalQuestion
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.time.Duration.Companion.milliseconds

class ReportFormatterTest {
    private val formatter = ReportFormatter(recallK = 5)

    @Test
    fun `summary compares the profiles on the same questions`() {
        val baseline =
            ProfileReport(
                "baseline",
                listOf(
                    report("q01", QuestionOutcome.Found(rank = 10), latencyMs = 40),
                    report("q02", QuestionOutcome.Found(rank = 2), latencyMs = 60),
                    report("q03", QuestionOutcome.NoExpectedAnswer, latencyMs = 50),
                ),
            )
        val multiQuery =
            ProfileReport(
                "multiquery-rrf",
                listOf(
                    report("q01", QuestionOutcome.Found(rank = 1), latencyMs = 1400),
                    report("q02", QuestionOutcome.Found(rank = 2), latencyMs = 1600),
                    report("q03", QuestionOutcome.NoExpectedAnswer, latencyMs = 9000),
                ),
            )

        val summary = formatter.summaryBlock(listOf(baseline, multiQuery))

        assertEquals(
            listOf(
                "══════════ Résultats ══════════",
                "profil          Recall@5       MRR    latence médiane",
                "baseline        1/2 (50 %)     0.300  0.05 s",
                "multiquery-rrf  2/2 (100 %)    0.750  1.60 s",
                "",
                "Ratées (hors top 5)",
                "baseline        q01",
                "multiquery-rrf  aucune",
                "",
                "Exclues (pas de réponse attendue) : q03",
            ),
            summary,
        )
    }

    @Test
    fun `totals never name a question`() {
        val baseline = ProfileReport("baseline", listOf(report("q01", QuestionOutcome.NotFound, latencyMs = 40)))

        val totals = formatter.totalsBlock(listOf(baseline))

        assertEquals(
            listOf(
                "══════════ Résultats ══════════",
                "profil    Recall@5       MRR    latence médiane",
                "baseline  0/1 (0 %)      0.000  0.04 s",
            ),
            totals,
        )
    }

    @Test
    fun `a passage without distance keeps the columns aligned`() {
        val report =
            report("q01", QuestionOutcome.NotFound, latencyMs = 40).copy(
                topResults =
                    listOf(
                        SearchResult("fiche-a", listOf("Garantie"), "Contenu", distance = 0.4521, score = 0.0325),
                        SearchResult("fiche-b", listOf("Garantie"), "Contenu", distance = null, score = 0.0164),
                    ),
            )

        val results = formatter.questionBlock(report).takeLast(2)

        assertEquals(
            listOf(
                "   1. 0.0325  0.452  fiche-a > Garantie",
                "   2. 0.0164  —      fiche-b > Garantie",
            ),
            results,
        )
    }

    private fun report(
        id: String,
        outcome: QuestionOutcome,
        latencyMs: Int,
    ) = QuestionReport(
        ScoredQuestion(EvalQuestion(id, "question $id", expected = null), outcome),
        topResults = emptyList(),
        latency = latencyMs.milliseconds,
    )
}
