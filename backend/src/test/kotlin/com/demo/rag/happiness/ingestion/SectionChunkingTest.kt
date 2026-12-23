package com.demo.rag.happiness.ingestion

import org.junit.jupiter.api.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SectionChunkingTest {
    private val chunker = SectionChunking()

    // ---------- chunk : API publique appelée par le service d'ingestion ----------

    @Test
    fun `chunk tags every chunk of the document with its documentId`() {
        val markdown =
            """
            # Conditions générales de vente

            ## Article 6 – Livraison
            Livraison en France métropolitaine.

            ## Article 9 – Échange de taille
            Échange sous 15 jours.
            """.trimIndent()

        val chunkedDocument = chunker.chunk("cgv", markdown)

        assertEquals(
            ChunkedDocument(
                title = "Conditions générales de vente",
                chunks =
                    listOf(
                        Chunk("cgv", listOf("Article 6 – Livraison"), "Livraison en France métropolitaine."),
                        Chunk("cgv", listOf("Article 9 – Échange de taille"), "Échange sous 15 jours."),
                    ),
            ),
            chunkedDocument,
        )
    }

    @Test
    fun `chunk rejects a document without a title line`() {
        val markdown =
            """
            ## Article 6 – Livraison
            Livraison en France métropolitaine.
            """.trimIndent()

        val exception = assertFailsWith<IllegalArgumentException> { chunker.chunk("sans-titre", markdown) }

        assertContains(exception.message.orEmpty(), "sans-titre")
    }

    // ---------- split : la logique de découpage ----------

    @Test
    fun `split cuts the markdown into one chunk per level 2 heading`() {
        val markdown =
            """
            ## Article 6 – Livraison
            Livraison en France métropolitaine.
            Frais : 6,90 €.

            ## Article 9 – Échange de taille
            Échange sous 15 jours.
            """.trimIndent()

        val chunks = chunker.split(DOCUMENT_ID, markdown)

        assertEquals(
            listOf(
                Chunk(
                    documentId = DOCUMENT_ID,
                    headings = listOf("Article 6 – Livraison"),
                    content = "Livraison en France métropolitaine.\nFrais : 6,90 €.",
                ),
                Chunk(
                    documentId = DOCUMENT_ID,
                    headings = listOf("Article 9 – Échange de taille"),
                    content = "Échange sous 15 jours.",
                ),
            ),
            chunks,
        )
    }

    @Test
    fun `split keeps the full heading path for level 3 headings`() {
        val markdown =
            """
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

        val chunks = chunker.split(DOCUMENT_ID, markdown)

        assertEquals(
            listOf(
                listOf("Article 6 – Livraison") to "Livraison en France métropolitaine.",
                listOf("Article 7 – Rétractation et retours", "7.1 Droit de rétractation") to "Rétractation sous 6 semaines.",
                listOf("Article 7 – Rétractation et retours", "7.2 Retour pour échange") to "Échange sous 15 jours.",
                // Retour à un titre de niveau 2 : "Article 7" sort de la pile
                listOf("Article 8 – Produit défectueux") to "Relivraison du même produit.",
            ),
            chunks.map { it.headings to it.content },
        )
    }

    @Test
    fun `split keeps the text before the first level 2 heading as a chunk without headings`() {
        val markdown =
            """
            # Perceuse-visseuse sans fil Hapi PV-18

            Référence : HT-PV18-2B. Prix : 129,90 € TTC.

            ## Présentation
            Perceuse-visseuse 18 V.
            """.trimIndent()

        val chunks = chunker.split(DOCUMENT_ID, markdown)

        assertEquals(
            listOf(
                // La ligne "# ..." est le titre du document : elle n'est pas dans le contenu
                emptyList<String>() to "Référence : HT-PV18-2B. Prix : 129,90 € TTC.",
                listOf("Présentation") to "Perceuse-visseuse 18 V.",
            ),
            chunks.map { it.headings to it.content },
        )
    }

    @Test
    fun `split ignores sections without content`() {
        val markdown =
            """
            # Conditions générales de vente

            ## Article 7 – Rétractation et retours

            ### 7.1 Droit de rétractation
            Rétractation sous 6 semaines.
            """.trimIndent()

        val chunks = chunker.split(DOCUMENT_ID, markdown)

        // Ni introduction vide, ni section "Article 7" sans texte directement dessous
        assertEquals(
            listOf(
                listOf("Article 7 – Rétractation et retours", "7.1 Droit de rétractation") to "Rétractation sous 6 semaines.",
            ),
            chunks.map { it.headings to it.content },
        )
    }

    companion object {
        private const val DOCUMENT_ID = "doc"
    }
}
