package com.demo.rag.happiness.profile

interface SearchPipeline {

    val profile: String

    fun search(question: String, limit: Long): List<SearchHit>

}
