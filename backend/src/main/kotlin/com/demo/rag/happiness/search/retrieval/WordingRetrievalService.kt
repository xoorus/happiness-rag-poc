package com.demo.rag.happiness.search.retrieval

import com.demo.rag.happiness.vectorstore.RetrievedChunk
import com.demo.rag.happiness.vectorstore.VectorStoreService
import org.springframework.stereotype.Component

@Component
class WordingRetrievalService(
    private val vectorStoreService: VectorStoreService,
) {
    fun searchByWords(
        question: String,
        limit: Long,
    ): List<RetrievedChunk> = vectorStoreService.searchByWords(question, limit)
}
