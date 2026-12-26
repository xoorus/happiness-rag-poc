package com.demo.rag.happiness.llm

interface LlmClient {
    /** Name of the model that answers, to tag measures. */
    val model: String

    fun prompt(
        systemPrompt: String,
        userMessage: String,
        call: LlmCall,
    ): String
}
