package com.demo.rag.happiness.eval.draft

import com.demo.rag.happiness.eval.question.EvalQuestion
import kotlin.test.Test
import kotlin.test.assertEquals

class DraftRulesTest {
    private val delivery = DraftResult.Source(1, "cgv", listOf("Livraison"), cited = true)
    private val returns = DraftResult.Source(2, "cgv", listOf("Retours"), cited = false)
    private val question = EvalQuestion("q01", "Question", expected = listOf("cgv > Livraison"))

    private fun draftResult(
        email: String,
        sources: List<DraftResult.Source>,
    ) = DraftResult(email, sources, DraftResult.Review("OK", emptyList()))

    private fun email(body: String) = "Objet : Test\n\nBonjour,\n\n$body\n\nCordialement,\nLe service client Atelier Happiness"

    @Test
    fun `a correct draft passes every rule`() {
        val checks = DraftRules.check(question, draftResult(email("Sous 5 jours [1]."), listOf(delivery, returns)))

        assertEquals(
            mapOf(
                DraftRule.FORMAT to true,
                DraftRule.PASSAGE_GIVEN to true,
                DraftRule.PASSAGE_CITED to true,
                DraftRule.VALID_CITATIONS to true,
            ),
            checks,
        )
    }

    @Test
    fun `the right passage given but not cited is told apart`() {
        val draft = draftResult(email("Voir [2]."), listOf(delivery.copy(cited = false), returns.copy(cited = true)))

        val checks = DraftRules.check(question, draft)

        assertEquals(true, checks[DraftRule.PASSAGE_GIVEN])
        assertEquals(false, checks[DraftRule.PASSAGE_CITED])
    }

    @Test
    fun `a citation of a passage that was never given is invalid`() {
        val checks = DraftRules.check(question, draftResult(email("Sous 5 jours [1][7]."), listOf(delivery)))

        assertEquals(false, checks[DraftRule.VALID_CITATIONS])
    }

    @Test
    fun `a missing signature breaks the format`() {
        val checks = DraftRules.check(question, draftResult("Objet : Test\n\nBonjour,\n\nOui [1].", listOf(delivery)))

        assertEquals(false, checks[DraftRule.FORMAT])
    }

    @Test
    fun `a question without answer only expects the draft to announce a check`() {
        val unanswerable = EvalQuestion("q50", "Question")

        val checks = DraftRules.check(unanswerable, draftResult(email("Ce point sera vérifié."), listOf(delivery)))

        assertEquals(mapOf(DraftRule.FORMAT to true, DraftRule.ANNOUNCES_CHECK to true), checks)
    }

    @Test
    fun `expected and forbidden values are checked as whole values`() {
        val battery = EvalQuestion("q04", "Question", must = listOf("3 mois|trois mois"), mustNot = listOf("6 mois"))

        fun values(body: String) =
            DraftRules
                .check(battery, draftResult(email(body), listOf(delivery)))
                .filterKeys { it == DraftRule.EXPECTED_VALUES || it == DraftRule.NO_FORBIDDEN_VALUE }
                .values
                .toList()

        assertEquals(listOf(true, true), values("La garantie est de **3 mois** [1]."))
        assertEquals(listOf(true, true), values("La garantie est de Trois\u00A0mois."))
        assertEquals(listOf(false, false), values("La garantie est de 6 mois."))
        assertEquals(listOf(false, true), values("La garantie est de 13 mois."))
    }
}
