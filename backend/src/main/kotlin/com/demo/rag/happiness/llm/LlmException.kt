package com.demo.rag.happiness.llm

class LlmException(
    message: String,
    cause: Throwable? = null,
) : RuntimeException(message, cause)
