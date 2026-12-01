package com.demo.rag.happiness.vectorstore

import com.demo.rag.happiness.embedding.Embedding
import com.demo.rag.happiness.ingestion.ChunkedDocument
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class VectorStoreImpl(
    private val jdbcClient: JdbcClient
) : VectorStore {

    @Transactional
    override fun save(
        documentId: String,
        chunkedDocument: ChunkedDocument,
        embeddings: List<Embedding>
    ) {
        require(chunkedDocument.chunks.size == embeddings.size) { "Chunks size is not equal to the embedding size" }
        jdbcClient.sql("DELETE FROM documents WHERE id = ?").params(documentId).update()
        jdbcClient.sql("INSERT INTO documents (id, title) VALUES (?, ?)").params(documentId, chunkedDocument.title).update()
        for (i in 0 until embeddings.size) {
            jdbcClient.sql("INSERT INTO chunks (document_id, position, headings, content, embedding) VALUES (?, ?, ?, ?, ?::vector)").params(
                documentId, i, chunkedDocument.chunks[i].headings.toTypedArray(), chunkedDocument.chunks[i].content, embeddings[i].values.joinToString(",", "[", "]")).update()
        }

    }
}