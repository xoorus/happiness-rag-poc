package com.demo.rag.happiness.search.pipelines

import com.demo.rag.happiness.search.SearchHit
import com.demo.rag.happiness.search.SearchPipeline
import com.demo.rag.happiness.search.retrieval.VectorRetrievalService
import com.demo.rag.happiness.search.retrieval.WordingRetrievalService
import com.demo.rag.happiness.search.rrf.ReciprocalRankFusion
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class HybridPipeline(
    private val vectorRetrievalService: VectorRetrievalService,
    private val wordingRetrieval: WordingRetrievalService,
    private val reciprocalRankFusion: ReciprocalRankFusion,
) : SearchPipeline {
    override val profile = "hybrid-rrf"

    private val log = LoggerFactory.getLogger(javaClass)

    override fun search(
        question: String,
        limit: Long,
    ): List<SearchHit> {
        val rawQuestionResults = vectorRetrievalService.search(question, CANDIDATES_PER_QUERY)

        val wordingRetrievalResults = wordingRetrieval.searchByWords(question, CANDIDATES_PER_QUERY)
        log.debug("wordingSearchQuestionResults: {}", wordingRetrievalResults)

        val fused = reciprocalRankFusion.merge(listOf(rawQuestionResults, wordingRetrievalResults), limit)
        log.debug("Fused results: {}", fused.map { "%.4f %s".format(it.score, it.chunk.documentId) })
        return fused.map { SearchHit(it.chunk, it.score) }
    }

    companion object {
        // Wider than the final limit: a passage ranked 9th by one query must reach the fusion
        // to be lifted by the other one. 20 is also the backend's own maximum for `limit`.
        private const val CANDIDATES_PER_QUERY = 20L
    }
}
