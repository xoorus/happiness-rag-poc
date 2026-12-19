package com.demo.rag.happiness.search.pipelines

import com.demo.rag.happiness.search.retrieval.VectorRetrievalService
import com.demo.rag.happiness.search.SearchHit
import com.demo.rag.happiness.search.SearchPipeline
import org.springframework.stereotype.Component

@Component
class BaselinePipeline(
    private val vectorRetrievalService: VectorRetrievalService,
) : SearchPipeline {

    override val profile = "baseline"

    override fun search(question: String, limit: Long): List<SearchHit> {
        return vectorRetrievalService.search(question, limit).map { SearchHit(it, score = null) }
    }

}
