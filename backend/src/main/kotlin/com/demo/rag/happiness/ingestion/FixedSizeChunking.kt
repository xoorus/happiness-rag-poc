package com.demo.rag.happiness.ingestion

class FixedSizeChunking(
    private val sizeInChars: Int,
    private val overlapInChars: Int,
) : ChunkMethod {
    override fun chunk(
        documentId: String,
        content: String,
    ): ChunkedDocument {
        TODO("Not yet implemented")
    }
}
