package com.demo.rag.happiness.documents

import com.demo.rag.happiness.ingestion.MarkdownChunker
import java.nio.file.Path
import kotlin.io.path.createDirectory
import kotlin.io.path.writeText
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir

class DocumentCatalogTest {

    @TempDir
    lateinit var root: Path

    private lateinit var catalog: DocumentCatalog

    @BeforeEach
    fun setUp() {
        val directory = root.resolve("documents").createDirectory()
        directory.resolve("guide.md").writeText("# Guide de retour\n\nTexte.")
        directory.resolve("cgv.md").writeText("# CGV\n\nTexte.")
        root.resolve("secret.md").writeText("# Secret\n\nTexte.")
        catalog = DocumentCatalog(directory.toString(), MarkdownChunker())
    }

    @Test
    fun `list returns the titles sorted by file name`() {
        assertEquals(listOf(DocumentSummary("cgv", "CGV"), DocumentSummary("guide", "Guide de retour")), catalog.list())
    }

    @Test
    fun `get returns the raw Markdown`() {
        assertEquals("# CGV\n\nTexte.", catalog.get("cgv").content)
    }

    @Test
    fun `get never reads outside the document directory`() {
        assertFailsWith<UnknownDocumentException> { catalog.get("../secret") }
    }
}
