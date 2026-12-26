package com.demo.rag.happiness.generation

import com.demo.rag.happiness.generation.DraftWarningType.NOT_IN_CITED_PASSAGE
import com.demo.rag.happiness.generation.DraftWarningType.NUMBER_WITHOUT_CITATION
import com.demo.rag.happiness.generation.DraftWarningType.UNKNOWN_CITATION
import com.demo.rag.happiness.generation.DraftWarningType.UNSOURCED_NUMBER
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class DraftValidatorTest {
    private val passages =
        listOf(
            Passage("CGV", listOf("Article 10"), "Le retour est possible pendant six semaines. Remboursement sous 14 jours."),
            Passage("Perceuse PV-18", listOf("Garantie"), "Batteries garanties 3 mois. Frais : 5 € TTC, sous 5 jours ouvrés."),
        )

    private fun review(
        email: String,
        question: String = "Question",
    ) = DraftValidator().review(email, question, passages)

    private fun warnings(
        email: String,
        question: String = "Question",
    ) = review(email, question).warnings

    @Test
    fun `numbers found in the cited passages raise nothing`() {
        val review = review("Objet : PV-18\n\n1. Retour sous 6 semaines [1].\n2. Frais de 5,00 euros [2].")

        assertEquals(DraftReview(ReviewStatus.OK, emptyList()), review)
    }

    @Test
    fun `a number that was not retrieved needs a human review`() {
        val review = review("La batterie est garantie 2 ans [2].")

        assertEquals(ReviewStatus.NEED_HUMAN_REVIEW, review.status)
        assertEquals(listOf(DraftWarning(UNSOURCED_NUMBER, "2 ans")), review.warnings)
    }

    @Test
    fun `the unit is part of the number`() {
        assertEquals(listOf(DraftWarning(UNSOURCED_NUMBER, "10 jours")), warnings("Sous 10 jours [1]."))
        assertEquals(listOf(DraftWarning(UNSOURCED_NUMBER, "5 jours")), warnings("Sous 5 jours [2]."))
    }

    @Test
    fun `a number repeated from the customer message is not made up`() {
        assertEquals(emptyList(), warnings("Vous l'avez depuis 8 mois.", question = "Elle a huit mois."))
    }

    @Test
    fun `citation problems are reported without asking for a review`() {
        val review = review("Garantie de 3 mois [1]. Retour sous 14 jours. Voir aussi [7].")

        assertEquals(ReviewStatus.OK, review.status)
        assertEquals(
            listOf(
                DraftWarning(NOT_IN_CITED_PASSAGE, "3 mois"),
                DraftWarning(NUMBER_WITHOUT_CITATION, "14 jours"),
                DraftWarning(UNKNOWN_CITATION, "[7]"),
            ),
            review.warnings,
        )
    }

    @Test
    fun `a citation written after the full stop belongs to its sentence`() {
        assertEquals(emptyList(), warnings("Retour sous 14 jours. [1]"))
    }
}
