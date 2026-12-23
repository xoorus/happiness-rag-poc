package com.demo.rag.happiness.vectorstore

import com.demo.rag.happiness.embedding.Embedding
import com.demo.rag.happiness.ingestion.ChunkedDocument
import org.springframework.jdbc.core.simple.JdbcClient
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class VectorStoreServiceImpl(
    private val jdbcClient: JdbcClient,
) : VectorStoreService {
    @Transactional
    override fun save(
        documentId: String,
        chunkedDocument: ChunkedDocument,
        embeddings: List<Embedding>,
    ) {
        require(chunkedDocument.chunks.size == embeddings.size) { "Chunks size is not equal to the embedding size" }
        jdbcClient.sql("DELETE FROM documents WHERE id = ?").params(documentId).update()
        jdbcClient.sql("INSERT INTO documents (id, title) VALUES (?, ?)").params(documentId, chunkedDocument.title).update()
        for (i in 0 until embeddings.size) {
            jdbcClient
                .sql(
                    "INSERT INTO chunks (document_id, position, headings, content, embedding) VALUES (?, ?, ?, ?, ?::vector)",
                ).params(
                    documentId,
                    i,
                    chunkedDocument.chunks[i].headings.toTypedArray(),
                    chunkedDocument.chunks[i].content,
                    embeddings[i].values.joinToString(",", "[", "]"),
                ).update()
        }
    }

    override fun search(
        embedding: Embedding,
        limit: Long,
    ): List<RetrievedChunk> =
        jdbcClient
            .sql(
                """
                SELECT id, document_id, headings, content, embedding <=> ?::vector AS distance 
                FROM chunks 
                ORDER BY distance 
                LIMIT ?
                """.trimIndent(),
            ).params(embedding.values, limit)
            .query { row, _ ->
                RetrievedChunk(
                    id = row.getLong("id"),
                    documentId = row.getString("document_id"),
                    headings = (row.getArray("headings").array as Array<String>).toList(),
                    content = row.getString("content"),
                    distance = row.getDouble("distance"),
                )
            }.list()

    override fun searchByWords(
        question: String,
        limit: Long,
    ): List<RetrievedChunk> =
        jdbcClient
            .sql(
                """
                SELECT c.id, c.document_id, c.headings, c.content
                FROM chunks c
                JOIN documents d ON d.id = c.document_id
                CROSS JOIN LATERAL (
                    SELECT to_tsvector('french', d.title || ' ' || array_to_string(c.headings, ' ') || ' ' || c.content) AS words
                ) p
                CROSS JOIN (
                    SELECT replace(plainto_tsquery('french', ?)::text, '&', '|')::tsquery AS query
                ) q
                WHERE p.words @@ q.query
                ORDER BY ts_rank(p.words, q.query) DESC, c.id
                LIMIT ?
                """.trimIndent(),
            ).params(question, limit)
            .query { row, _ ->
                RetrievedChunk(
                    id = row.getLong("id"),
                    documentId = row.getString("document_id"),
                    headings = (row.getArray("headings").array as Array<String>).toList(),
                    content = row.getString("content"),
                    distance = null,
                )
            }.list()
}
