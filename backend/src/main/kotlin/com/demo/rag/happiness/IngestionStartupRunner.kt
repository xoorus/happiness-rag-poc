package com.demo.rag.happiness

import com.demo.rag.happiness.ingestion.ChunkedDocument
import com.demo.rag.happiness.ingestion.DocumentIngestionService
import com.demo.rag.happiness.ingestion.IngestedDocument
import com.demo.rag.happiness.ingestion.MarkdownChunker
import org.slf4j.LoggerFactory
import org.springframework.boot.ApplicationArguments
import org.springframework.boot.ApplicationRunner
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.stereotype.Component

/**
 * Déclencheur de l'ingestion : exécuté une fois, juste après le démarrage de l'application.
 * Actif uniquement si `ingestion.on-startup: true` dans application.yaml.
 */
@Component
@ConditionalOnProperty(prefix = "ingestion", name = ["on-startup"], havingValue = "true")
class IngestionStartupRunner(
    private val documentIngestionService: DocumentIngestionService,
) : ApplicationRunner {
    private val log = LoggerFactory.getLogger(javaClass)

    override fun run(args: ApplicationArguments) {

        val chunkedDocuments: List<ChunkedDocument> = documentIngestionService.ingestAll()
        log.info("Ingestion terminée : {} documents, {} chunks", chunkedDocuments.size, chunkedDocuments.sumOf { it.chunks.size })
    }
}