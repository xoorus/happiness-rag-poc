package com.demo.rag.happiness.vectorstore

import com.demo.rag.happiness.embedding.Embedding
import com.demo.rag.happiness.ingestion.ChunkedDocument
import com.demo.rag.happiness.retrieval.RetrievedChunk

interface VectorStoreService {

    /**
     * Enregistre les passages d'un document et leurs vecteurs, en remplaçant la version précédente du document.
     * `embeddings[i]` est le vecteur de `chunkedDocument.chunks[i]`.
     */
    fun save(documentId: String, chunkedDocument: ChunkedDocument, embeddings: List<Embedding>)

    fun search(embedding: Embedding, limit: Long) : List<RetrievedChunk>
}
