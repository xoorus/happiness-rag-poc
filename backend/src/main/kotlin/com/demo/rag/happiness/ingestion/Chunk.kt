package com.demo.rag.happiness.ingestion

data class Chunk(
    val documentId: String,
    val headings: List<String>,
    val content: String,
)
