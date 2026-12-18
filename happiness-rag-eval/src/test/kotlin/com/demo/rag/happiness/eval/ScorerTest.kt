package com.demo.rag.happiness.eval

import kotlin.test.Test
import kotlin.test.assertEquals

class ScorerTest {

    @Test
    fun `outcome is the rank of the expected key among the results`() {
        val expectedKey = "cgv > Article 9 – Échange de taille"
        val resultKeys = listOf("fiche-veste > Guide des tailles", "cgv > Article 9 – Échange de taille")

        val outcome = Scorer.outcomeOf(expectedKey, resultKeys)

        assertEquals(QuestionOutcome.Found(rank = 2), outcome)
    }

    @Test
    fun `outcome is not found when the expected key is absent from the results`() {
        val expectedKey = "cgv > Article 8 – Produit défectueux"
        val resultKeys = listOf("fiche-perceuse > Présentation")

        val outcome = Scorer.outcomeOf(expectedKey, resultKeys)

        assertEquals(QuestionOutcome.NotFound, outcome)
    }

    @Test
    fun `recall counts hits within k and leaves out questions without an expected answer`() {
        val outcomes = listOf(
            QuestionOutcome.Found(rank = 1),
            QuestionOutcome.Found(rank = 9),
            QuestionOutcome.NotFound,
            QuestionOutcome.NoExpectedAnswer,
        )

        val recall = Scorer.recallAt(5, outcomes)

        assertEquals(Recall(k = 5, hits = 1, total = 3), recall)
    }

    @Test
    fun `mean reciprocal rank counts a passage never found as zero and leaves out questions without an expected answer`() {
        val outcomes = listOf(
            QuestionOutcome.Found(rank = 1),
            QuestionOutcome.Found(rank = 2),
            QuestionOutcome.NotFound,
            QuestionOutcome.NoExpectedAnswer,
        )

        val meanReciprocalRank = Scorer.meanReciprocalRank(outcomes)

        assertEquals(0.5, meanReciprocalRank, 1e-9)
    }
}
