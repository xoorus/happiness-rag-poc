package com.demo.rag.happiness.eval

/**
 * One entry of data/questions.yaml. `expected` is null when the documents hold no answer.
 * The other YAML fields (related, facts, trap) are for the generation eval and are ignored here.
 */
data class EvalQuestion(
    val id: String,
    val question: String,
    val expected: String?,
)
