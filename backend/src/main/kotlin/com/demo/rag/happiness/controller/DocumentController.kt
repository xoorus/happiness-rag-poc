package com.demo.rag.happiness.controller

import com.demo.rag.happiness.documents.Document
import com.demo.rag.happiness.documents.DocumentCatalog
import com.demo.rag.happiness.documents.DocumentSummary
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/documents")
class DocumentController(
    private val documentCatalog: DocumentCatalog,
) {
    @GetMapping
    fun list(): List<DocumentSummary> = documentCatalog.list()

    @GetMapping("/{id}")
    fun get(
        @PathVariable id: String,
    ): Document = documentCatalog.get(id)
}
