package com.demo.rag.happiness.search.retrieval

import com.demo.rag.happiness.embedding.EmbeddingService
import com.demo.rag.happiness.vectorstore.RetrievedChunk
import com.demo.rag.happiness.vectorstore.VectorStoreService
import org.springframework.stereotype.Service

@Service
class VectorRetrievalService(
    private val embeddingService: EmbeddingService,
    private val vectorStoreService: VectorStoreService,
) {
    fun search(
        question: String,
        limit: Long,
    ): List<RetrievedChunk> {
        val embeddedQuery = embeddingService.embedQuery(question)
        return vectorStoreService.search(embeddedQuery, limit)
    }
}
