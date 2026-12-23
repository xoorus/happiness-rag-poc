package com.demo.rag.happiness.llm

/** Why the LLM is called: these two values become metric labels. Never put free text here. */
data class LlmCall(
    val profile: String,
    val operation: LlmOperation,
)

enum class LlmOperation(
    val label: String,
) {
    REWRITE("rewrite"),
    DRAFT("draft"),
}
