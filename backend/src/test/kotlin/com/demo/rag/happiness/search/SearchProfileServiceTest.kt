package com.demo.rag.happiness.search

import com.demo.rag.happiness.vectorstore.RetrievedChunk
import io.micrometer.core.instrument.simple.SimpleMeterRegistry
import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class SearchProfileServiceTest {
    private val baseline = FakePipeline("baseline", hit(id = 1))
    private val multiQuery = FakePipeline("multiquery-rrf", hit(id = 2))
    private val service = SearchProfileService(listOf(multiQuery, baseline), SimpleMeterRegistry())

    @Test
    fun `search runs only the pipeline of the requested profile`() {
        val hits = service.search("baseline", "question", limit = 5)

        assertEquals(listOf(1L), hits.map { it.chunk.id })
        assertEquals(0, multiQuery.calls)
    }

    @Test
    fun `an unknown profile is rejected without running any search`() {
        val exception =
            assertFailsWith<UnknownSearchProfileException> {
                service.search("multiquery", "question", limit = 5)
            }

        assertEquals("Unknown search profile \"multiquery\" (available: baseline, multiquery-rrf)", exception.message)
        assertEquals(0, baseline.calls + multiQuery.calls)
    }

    private fun hit(id: Long) = SearchHit(RetrievedChunk(id, "doc", listOf("Section"), "Contenu", 0.5), score = null)

    private class FakePipeline(
        override val profile: String,
        private val hit: SearchHit,
    ) : SearchPipeline {
        var calls = 0

        override fun search(
            question: String,
            limit: Long,
        ): List<SearchHit> {
            calls++
            return listOf(hit)
        }
    }
}
