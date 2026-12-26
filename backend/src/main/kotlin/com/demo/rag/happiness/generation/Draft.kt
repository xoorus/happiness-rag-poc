package com.demo.rag.happiness.generation

data class Draft(
    val email: String,
    val sources: List<DraftSource>,
    val review: DraftReview,
)

// number : le [n] sous lequel le passage a été présenté au LLM
data class DraftSource(
    val number: Int,
    val documentId: String,
    val documentTitle: String,
    val headings: List<String>,
    val content: String,
    val cited: Boolean,
)
