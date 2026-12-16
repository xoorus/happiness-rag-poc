package com.demo.rag.happiness.multiquery

import com.demo.rag.happiness.retrieval.RetrievalService
import com.demo.rag.happiness.retrieval.RetrievedChunk
import org.springframework.stereotype.Service

@Service
class MultiQueryService(
    private val retrievalService: RetrievalService
) {

    fun search(question: String, limit: Long): List<RetrievedChunk> {
        val rawQuestionResults = retrievalService.search(question, limit)
        val reffinedQuestion = rewriteQuestion(question)
        val reffinedQuestionResults = retrievalService.search(reffinedQuestion, limit)
        TODO("inject ReciprocalRankFusion + fuse()")
    }

    private fun rewriteQuestion(question: String) : String {
        TODO("inject LLM and query it")
    }

}