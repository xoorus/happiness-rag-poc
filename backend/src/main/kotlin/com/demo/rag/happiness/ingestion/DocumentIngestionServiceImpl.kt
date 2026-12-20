package com.demo.rag.happiness.ingestion

import com.demo.rag.happiness.embedding.EmbeddingDocument
import com.demo.rag.happiness.embedding.EmbeddingService
import com.demo.rag.happiness.vectorstore.VectorStoreService
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import kotlin.io.path.Path
import kotlin.io.path.listDirectoryEntries
import kotlin.io.path.nameWithoutExtension
import kotlin.io.path.readText

@Service
class DocumentIngestionServiceImpl(
    @Value("\${ingestion.document-dir}")
    private val documentDir: String,
    private val chunkMethod: ChunkMethod,
    private val embeddingService: EmbeddingService,
    private val vectorStore: VectorStoreService,
) : DocumentIngestionService {
    private val log = LoggerFactory.getLogger(javaClass)

    override fun ingestAll() {
        val directory = Path(documentDir)
        log.info("Ingestion des documents de {}", directory.toAbsolutePath().normalize())

        // Document par document : les chunks et les vecteurs d'un même document restent ensemble
        directory.listDirectoryEntries("*.md").sorted().forEach { file ->
            val documentId = file.nameWithoutExtension

            // 1. Découper le texte en passages
            val chunkedDocument = chunkMethod.chunk(documentId, file.readText())

            // 2. Vectoriser tous les passages du document en un seul appel
            //    (embeddings[i] correspond à chunkedDocument.chunks[i])
            val embeddings =
                embeddingService.embedDocuments(
                    chunkedDocument.chunks.map { chunk ->
                        EmbeddingDocument(
                            title = (listOf(chunkedDocument.title) + chunk.headings).joinToString(" > "),
                            content = chunk.content,
                        )
                    },
                )

            // 3. Enregistrer les passages et leurs vecteurs en base (remplace l'ancienne version du document)
            vectorStore.save(documentId, chunkedDocument, embeddings)

            log.info(
                "{} : {} chunks, {} vecteurs de {} nombres, enregistrés",
                documentId,
                chunkedDocument.chunks.size,
                embeddings.size,
                embeddings.firstOrNull()?.dimension,
            )
        }
    }
}
