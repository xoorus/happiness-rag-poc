package com.demo.rag.happiness.eval.draft

/** The eval's own copy of the response of POST /drafts. */
data class DraftResult(
    val email: String,
    val sources: List<Source>,
    val review: Review,
) {
    data class Review(
        val status: String,
        val warnings: List<Warning>,
    ) {
        val needsHuman: Boolean
            get() = status == "NEED_HUMAN_REVIEW"
    }

    data class Warning(
        val type: String,
        val value: String,
    )

    data class Source(
        val number: Int,
        val documentId: String,
        val headings: List<String>,
        val cited: Boolean,
        val content: String = "",
    ) {
        /** Same format as `expected` in questions.yaml. */
        val key: String
            get() = (listOf(documentId) + headings).joinToString(" > ")
    }
}
