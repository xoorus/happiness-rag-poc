package com.demo.rag.happiness.search

import com.demo.rag.happiness.search.rrf.ReciprocalRankFusionImpl
import com.demo.rag.happiness.vectorstore.RetrievedChunk
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class ReciprocalRankFusionImplTest {
    private val fusion = ReciprocalRankFusionImpl()

    @Test
    fun `a passage found by both searches beats a passage ranked first by only one`() {
        val article8 = chunk(id = 8, distance = 0.701)
        val firstOfRawOnly = chunk(id = 100, distance = 0.644)
        val rawResults = listOf(firstOfRawOnly) + fillers(101..107) + listOf(article8)
        val refinedResults = listOf(article8.copy(distance = 0.452)) + fillers(201..204)

        val fused = fusion.merge(listOf(rawResults, refinedResults), limit = 5)

        assertEquals(listOf(8L, 100L), fused.take(2).map { it.chunk.id })
        assertEquals(1.0 / (60 + 9) + 1.0 / (60 + 1), fused.first().score, 1e-9)
    }

    @Test
    fun `a passage found by both searches keeps its smallest distance`() {
        val rawResults = listOf(chunk(id = 8, distance = 0.701))
        val refinedResults = listOf(chunk(id = 8, distance = 0.452))

        val fused = fusion.merge(listOf(rawResults, refinedResults), limit = 5)

        assertEquals(listOf(0.452), fused.map { it.chunk.distance })
    }

    @Test
    fun `a passage also found by words keeps its distance whatever the order of the searches`() {
        val foundByMeaning = listOf(chunk(id = 8, distance = 0.452))
        val foundByWords = listOf(chunk(id = 8, distance = null))

        val meaningFirst = fusion.merge(listOf(foundByMeaning, foundByWords), limit = 5)
        val wordsFirst = fusion.merge(listOf(foundByWords, foundByMeaning), limit = 5)

        assertEquals(listOf(0.452), meaningFirst.map { it.chunk.distance })
        assertEquals(listOf(0.452), wordsFirst.map { it.chunk.distance })
    }

    @Test
    fun `the fused list is cut at the requested limit`() {
        val rawResults = fillers(1..20)
        val refinedResults = fillers(21..40)

        val fused = fusion.merge(listOf(rawResults, refinedResults), limit = 5)

        assertEquals(5, fused.size)
    }

    private fun fillers(ids: IntRange): List<RetrievedChunk> = ids.map { chunk(id = it.toLong(), distance = 0.9) }

    private fun chunk(
        id: Long,
        distance: Double?,
    ) = RetrievedChunk(
        id = id,
        documentId = "doc-$id",
        headings = listOf("Section $id"),
        content = "Contenu $id",
        distance = distance,
    )
}
