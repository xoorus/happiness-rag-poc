package com.demo.rag.happiness.ingestion

interface ChunkMethod {
    fun chunk(
        documentId: String,
        content: String,
    ): ChunkedDocument
}
