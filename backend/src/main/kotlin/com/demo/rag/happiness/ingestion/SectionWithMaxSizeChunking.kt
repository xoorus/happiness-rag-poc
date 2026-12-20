package com.demo.rag.happiness.ingestion

class SectionWithMaxSizeChunking(
    private val maxSizeInChars: Int,
) : ChunkMethod {
    override fun chunk(
        documentId: String,
        content: String,
    ): ChunkedDocument {
        TODO("Not yet implemented")
    }
}
