package com.demo.rag.happiness.ingestion

import org.springframework.stereotype.Service
import kotlin.io.path.Path
import kotlin.io.path.fileSize
import kotlin.io.path.listDirectoryEntries
import kotlin.io.path.nameWithoutExtension

@Service
class DocumentIngestionServiceImpl : DocumentIngestionService {

    override fun ingestAll(): List<IngestedDocument> {
        val documentLocation = "../data/documents"
        return Path(documentLocation)
            .listDirectoryEntries("*.md")
            .sorted()
            .map { IngestedDocument(it.nameWithoutExtension, it.fileSize()) }
    }
}