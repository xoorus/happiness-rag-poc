package com.demo.rag.happiness.ingestion

interface DocumentIngestionService {
    fun ingestAll(): List<IngestedDocument>
}