package com.demo.rag.happiness.eval.question

import com.fasterxml.jackson.annotation.JsonProperty

/**
 * One entry of a questions file. A single string is accepted wherever the YAML expects a list.
 * `facts` and `trap` describe what a draft should say; the other YAML field (related) is ignored.
 */
data class EvalQuestion(
    val id: String,
    val question: String,
    /** Passages that each answer the question on their own. */
    val expected: List<String>? = null,
    /** Passages needed together, for a question with several parts. Each entry may list alternatives. */
    @param:JsonProperty("expected_all")
    val expectedAll: List<List<String>>? = null,
    val facts: List<String> = emptyList(),
    val trap: String? = null,
    /** Values a right draft contains. Each entry may list accepted spellings separated by "|". */
    val must: List<String> = emptyList(),
    /** Values that reveal a wrong answer, written the same way. */
    @param:JsonProperty("must_not")
    val mustNot: List<String> = emptyList(),
) {
    /** Every need must be met by one of its passages. Null when the documents hold no answer. */
    val needs: List<List<String>>?
        get() = expectedAll ?: expected?.let { listOf(it) }
}
