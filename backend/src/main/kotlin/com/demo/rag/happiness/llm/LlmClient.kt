package com.demo.rag.happiness.llm

interface LlmClient {
    fun prompt(
        systemPrompt: String,
        userMessage: String,
    ): String
}
