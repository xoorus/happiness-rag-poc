package com.demo.rag.happiness.embedding

class EmbeddingException(
    message: String,
    cause: Throwable? = null,
) : RuntimeException(message, cause)
