package com.demo.rag.happiness.documents

import com.demo.rag.happiness.ingestion.SectionChunking
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.nio.file.Path
import kotlin.io.path.Path
import kotlin.io.path.listDirectoryEntries
import kotlin.io.path.nameWithoutExtension
import kotlin.io.path.readText

data class DocumentSummary(
    val id: String,
    val title: String,
)

data class Document(
    val id: String,
    val title: String,
    val content: String,
)

// Lecture des documents Markdown tels qu'ils sont sur le disque (ceux que l'ingestion indexe)
@Service
class DocumentCatalog(
    @Value("\${ingestion.document-dir}")
    private val documentDir: String,
    private val sectionChunking: SectionChunking,
) {
    fun list(): List<DocumentSummary> = files().map { read(it) }.map { DocumentSummary(it.id, it.title) }

    // L'identifiant n'est jamais transformé en chemin : on le cherche parmi les fichiers existants
    fun get(id: String): Document =
        files().firstOrNull { it.nameWithoutExtension == id }?.let { read(it) }
            ?: throw UnknownDocumentException(id)

    private fun files(): List<Path> = Path(documentDir).listDirectoryEntries("*.md").sorted()

    private fun read(file: Path): Document {
        val id = file.nameWithoutExtension
        val content = file.readText()
        return Document(id, sectionChunking.chunk(id, content).title, content)
    }
}
