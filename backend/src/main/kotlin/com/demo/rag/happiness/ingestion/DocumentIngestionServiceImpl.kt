package com.demo.rag.happiness.ingestion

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
    private val markdownChunker: MarkdownChunker,
) : DocumentIngestionService {

    private val log = LoggerFactory.getLogger(javaClass)

    override fun ingestAll(): List<ChunkedDocument> {
        val directory = Path(documentDir)
        log.info("Ingestion des documents de {}", directory.toAbsolutePath().normalize())

        return directory.listDirectoryEntries("*.md").sorted().map { file ->
            val documentId = file.nameWithoutExtension
            val chunkedDocument = markdownChunker.chunk(documentId, file.readText())
            log.info("{} : {} chunks", documentId, chunkedDocument.chunks.size)
            chunkedDocument
        }
    }
}
