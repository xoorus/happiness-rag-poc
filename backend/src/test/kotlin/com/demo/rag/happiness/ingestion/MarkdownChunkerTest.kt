package com.demo.rag.happiness.ingestion

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class MarkdownChunkerTest {

    private val chunker = MarkdownChunker()

    @Test
    fun `split cuts the markdown into one section per level 2 heading`() {
        val markdown = """
            ## Article 6 – Livraison
            Livraison en France métropolitaine.
            Frais : 6,90 €.

            ## Article 9 – Échange de taille
            Échange sous 15 jours.
        """.trimIndent()

        val sections = chunker.split(markdown)

        assertEquals(
            listOf(
                Section(
                    headings = listOf("Article 6 – Livraison"),
                    content = "Livraison en France métropolitaine.\nFrais : 6,90 €.",
                ),
                Section(
                    headings = listOf("Article 9 – Échange de taille"),
                    content = "Échange sous 15 jours.",
                ),
            ),
            sections,
        )
    }

    @Test
    fun `split keeps the full heading path for level 3 headings`() {
        val markdown = """
            ## Article 6 – Livraison
            Livraison en France métropolitaine.

            ## Article 7 – Rétractation et retours

            ### 7.1 Droit de rétractation
            Rétractation sous 6 semaines.

            ### 7.2 Retour pour échange
            Échange sous 15 jours.

            ## Article 8 – Produit défectueux
            Relivraison du même produit.
        """.trimIndent()

        val sections = chunker.split(markdown)

        assertEquals(
            listOf(
                Section(
                    headings = listOf("Article 6 – Livraison"),
                    content = "Livraison en France métropolitaine.",
                ),
                Section(
                    headings = listOf("Article 7 – Rétractation et retours", "7.1 Droit de rétractation"),
                    content = "Rétractation sous 6 semaines.",
                ),
                Section(
                    headings = listOf("Article 7 – Rétractation et retours", "7.2 Retour pour échange"),
                    content = "Échange sous 15 jours.",
                ),
                // Retour à un titre de niveau 2 : "Article 7" sort de la pile
                Section(
                    headings = listOf("Article 8 – Produit défectueux"),
                    content = "Relivraison du même produit.",
                ),
            ),
            sections,
        )
    }

    @Test
    fun `split keeps the text before the first level 2 heading as a section without headings`() {
        val markdown = """
            # Perceuse-visseuse sans fil Hapi PV-18

            Référence : HT-PV18-2B. Prix : 129,90 € TTC.

            ## Présentation
            Perceuse-visseuse 18 V.
        """.trimIndent()

        val sections = chunker.split(markdown)

        assertEquals(
            listOf(
                // La ligne "# ..." est le titre du document : elle n'est pas dans le contenu
                Section(
                    headings = emptyList(),
                    content = "Référence : HT-PV18-2B. Prix : 129,90 € TTC.",
                ),
                Section(
                    headings = listOf("Présentation"),
                    content = "Perceuse-visseuse 18 V.",
                ),
            ),
            sections,
        )
    }

    @Test
    fun `split ignores sections without content`() {
        val markdown = """
            # Conditions générales de vente

            ## Article 7 – Rétractation et retours

            ### 7.1 Droit de rétractation
            Rétractation sous 6 semaines.
        """.trimIndent()

        val sections = chunker.split(markdown)

        // Ni introduction vide, ni section "Article 7" sans texte directement dessous
        assertEquals(
            listOf(
                Section(
                    headings = listOf("Article 7 – Rétractation et retours", "7.1 Droit de rétractation"),
                    content = "Rétractation sous 6 semaines.",
                ),
            ),
            sections,
        )
    }
}
