package com.demo.rag.happiness.search

import org.springframework.stereotype.Component

@Component
class BaselinePipeline(
    private val retrievalService: RetrievalService,
) : SearchPipeline {

    override val profile = "baseline"

    override fun search(question: String, limit: Long): List<SearchHit> {
        return retrievalService.search(question, limit).map { SearchHit(it, score = null) }
    }

}
