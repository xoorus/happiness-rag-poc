package com.demo.rag.happiness.eval

/**
 * The eval's own copy of one item returned by GET /search.
 * The eval never imports backend classes: it only knows the JSON contract (black box).
 */
data class SearchResult(
    val documentId: String,
    val headings: List<String>,
    val content: String,
    val distance: Double,
    /** Reciprocal rank fusion score: the results are sorted by it, not by distance. */
    val score: Double,
) {
    /** Same format as `expected` in questions.yaml: the document id, then the heading path. */
    val key: String
        get() = (listOf(documentId) + headings).joinToString(" > ")
}
