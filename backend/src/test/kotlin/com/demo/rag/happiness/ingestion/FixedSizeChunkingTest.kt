package com.demo.rag.happiness.ingestion

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class FixedSizeChunkingTest {
    @Test
    fun `cuts the text at the last space that fits, without any heading`() {
        val chunking = FixedSizeChunking(sizeInChars = 10, overlapInChars = 0)
        val markdown =
            """
            # Conditions générales de vente

            ## Article 6 – Livraison
            Livraison sous 5 jours.
            """.trimIndent()

        val chunkedDocument = chunking.chunk("cgv", markdown)

        assertEquals(
            ChunkedDocument(
                title = "Conditions générales de vente",
                chunks =
                    listOf(
                        Chunk("cgv", emptyList(), "Livraison"),
                        Chunk("cgv", emptyList(), "sous 5"),
                        Chunk("cgv", emptyList(), "jours."),
                    ),
            ),
            chunkedDocument,
        )
    }

    @Test
    fun `cuts inside a word that is longer than the size`() {
        assertEquals(listOf("anticon", "stituti", "on ok"), contentsOf("anticonstitution ok", sizeInChars = 7))
    }

    @Test
    fun `keeps the whole remainder when it fits`() {
        assertEquals(listOf("Sous 5 jours."), contentsOf("Sous 5 jours.", sizeInChars = 13))
    }

    @Test
    fun `rejects an overlap while it is not implemented`() {
        assertFailsWith<IllegalArgumentException> { FixedSizeChunking(sizeInChars = 10, overlapInChars = 2) }
    }

    private fun contentsOf(
        text: String,
        sizeInChars: Int,
    ): List<String> =
        FixedSizeChunking(sizeInChars, overlapInChars = 0)
            .chunk("doc", "# Titre\n$text")
            .chunks
            .map { it.content }
}
