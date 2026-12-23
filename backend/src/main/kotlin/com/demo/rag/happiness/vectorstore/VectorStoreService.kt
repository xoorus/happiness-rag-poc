package com.demo.rag.happiness.vectorstore

import com.demo.rag.happiness.embedding.Embedding
import com.demo.rag.happiness.ingestion.ChunkedDocument

interface VectorStoreService {
    // embeddings[i] is the chunks[i] 's vector
    fun save(
        documentId: String,
        chunkedDocument: ChunkedDocument,
        embeddings: List<Embedding>,
    )

    fun search(
        embedding: Embedding,
        limit: Long,
    ): List<RetrievedChunk>

    fun searchByWords(
        question: String,
        limit: Long,
    ): List<RetrievedChunk>
}
