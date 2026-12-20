package com.demo.rag.happiness.search

interface SearchPipeline {
    val profile: String

    fun search(
        question: String,
        limit: Long,
    ): List<SearchHit>
}
