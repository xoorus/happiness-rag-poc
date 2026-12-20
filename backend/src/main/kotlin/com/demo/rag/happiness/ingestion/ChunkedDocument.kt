package com.demo.rag.happiness.ingestion

data class ChunkedDocument(
    val title: String,
    val chunks: List<Chunk>,
)
