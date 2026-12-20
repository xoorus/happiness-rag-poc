package com.demo.rag.happiness.controller

import com.demo.rag.happiness.ingestion.DocumentIngestionService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/reindex")
class ReindexController(
    private val documentIngestionService: DocumentIngestionService,
) {
    @PostMapping
    fun reindex() {
        documentIngestionService.ingestAll()
    }
}
