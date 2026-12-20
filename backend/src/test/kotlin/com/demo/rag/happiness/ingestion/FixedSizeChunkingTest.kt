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
    fun `repeats the last words of the previous chunk`() {
        assertEquals(
            listOf("aaa bbb", "bbb ccc", "ccc ddd"),
            contentsOf("aaa bbb ccc ddd", sizeInChars = 7, overlapInChars = 3),
        )
    }

    @Test
    fun `starts the overlap at the next whole word`() {
        assertEquals(
            listOf("aaa bbb", "bbb ccc", "ccc ddd"),
            contentsOf("aaa bbb ccc ddd", sizeInChars = 7, overlapInChars = 5),
        )
    }

    @Test
    fun `moves forward even when a chunk is shorter than the overlap`() {
        assertEquals(
            listOf("a", "bbbbbbb", "c"),
            contentsOf("a bbbbbbb c", sizeInChars = 7, overlapInChars = 6),
        )
    }

    @Test
    fun `skips the overlap when it would only repeat the previous chunk`() {
        assertEquals(
            listOf("aaa bbb", "ccccccc", "c"),
            contentsOf("aaa bbb cccccccc", sizeInChars = 7, overlapInChars = 3),
        )
    }

    @Test
    fun `rejects an overlap that is not smaller than the size`() {
        assertFailsWith<IllegalArgumentException> { FixedSizeChunking(sizeInChars = 10, overlapInChars = 10) }
    }

    private fun contentsOf(
        text: String,
        sizeInChars: Int,
        overlapInChars: Int = 0,
    ): List<String> =
        FixedSizeChunking(sizeInChars, overlapInChars)
            .chunk("doc", "# Titre\n$text")
            .chunks
            .map { it.content }
}
