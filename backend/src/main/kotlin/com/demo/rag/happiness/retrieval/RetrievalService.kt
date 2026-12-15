package com.demo.rag.happiness.controller

import com.demo.rag.happiness.embedding.EmbeddingService
import com.demo.rag.happiness.retrieval.RetrievedChunk
import com.demo.rag.happiness.vectorstore.VectorStoreService
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class SearchService(
    val embeddingService: EmbeddingService,
    val vectoreStoreService: VectorStoreService
) {

    private val log = LoggerFactory.getLogger(javaClass)

    fun search(question: String, limit: Long): List<RetrievedChunk> {
        val embeddedQuery = embeddingService.embedQuery(question)
        return vectoreStoreService.get(embeddedQuery, limit)
    }
}