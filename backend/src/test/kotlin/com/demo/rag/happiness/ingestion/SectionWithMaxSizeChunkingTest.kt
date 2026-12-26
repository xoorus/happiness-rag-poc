package com.demo.rag.happiness.ingestion

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SectionWithMaxSizeChunkingTest {
    @Test
    fun `keeps a section that fits as a single chunk with its headings`() {
        val chunking = SectionWithMaxSizeChunking(maxSizeInChars = 100)
        val markdown =
            """
            # Conditions générales de vente

            ## Article 6 – Livraison
            Livraison sous 5 jours.

            ## Article 9 – Échange
            Échange sous 15 jours.
            """.trimIndent()

        assertEquals(
            ChunkedDocument(
                title = "Conditions générales de vente",
                chunks =
                    listOf(
                        Chunk("cgv", listOf("Article 6 – Livraison"), "Livraison sous 5 jours."),
                        Chunk("cgv", listOf("Article 9 – Échange"), "Échange sous 15 jours."),
                    ),
            ),
            chunking.chunk("cgv", markdown),
        )
    }

    @Test
    fun `cuts a section that is too long and keeps its headings on every piece`() {
        val chunking = SectionWithMaxSizeChunking(maxSizeInChars = 7)
        val markdown = "# Titre\n\n## Livraison\n### France\naaa bbb ccc ddd"

        assertEquals(
            listOf(
                Chunk("doc", listOf("Livraison", "France"), "aaa bbb"),
                Chunk("doc", listOf("Livraison", "France"), "ccc ddd"),
            ),
            chunking.chunk("doc", markdown).chunks,
        )
    }

    @Test
    fun `never mixes two sections in one chunk`() {
        val chunking = SectionWithMaxSizeChunking(maxSizeInChars = 7)
        val markdown = "# Titre\n\n## A\naaa bbb ccc\n\n## B\nddd"

        assertEquals(
            listOf(
                Chunk("doc", listOf("A"), "aaa bbb"),
                Chunk("doc", listOf("A"), "ccc"),
                Chunk("doc", listOf("B"), "ddd"),
            ),
            chunking.chunk("doc", markdown).chunks,
        )
    }

    @Test
    fun `overlaps the pieces of one section but never across sections`() {
        val chunking = SectionWithMaxSizeChunking(maxSizeInChars = 7, overlapInChars = 3)
        val markdown = "# Titre\n\n## A\naaa bbb ccc\n\n## B\nddd"

        assertEquals(
            listOf(
                Chunk("doc", listOf("A"), "aaa bbb"),
                Chunk("doc", listOf("A"), "bbb ccc"),
                Chunk("doc", listOf("B"), "ddd"),
            ),
            chunking.chunk("doc", markdown).chunks,
        )
    }

    @Test
    fun `rejects a size that is not positive`() {
        assertFailsWith<IllegalArgumentException> { SectionWithMaxSizeChunking(maxSizeInChars = 0) }
    }
}
