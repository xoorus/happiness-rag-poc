package com.demo.rag.happiness.eval.search

/**
 * The eval's own copy of one item returned by GET /search.
 * The eval never imports backend classes: it only knows the JSON contract (black box).
 */
data class SearchResult(
    val documentId: String,
    val headings: List<String>,
    val content: String,
    /** Cosine distance; null when only the keyword search found the passage. */
    val distance: Double?,
    /** Reciprocal rank fusion score; null when the profile sorts by distance, without any fusion. */
    val score: Double?,
) {
    /** Same format as `expected` in questions.yaml: the document id, then the heading path. */
    val key: String
        get() = (listOf(documentId) + headings).joinToString(" > ")
}
