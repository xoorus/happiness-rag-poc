package com.demo.rag.happiness.retrieval

data class RetrievedChunk(val id: Long,
                          val documentId: String,
                          val headings: List<String>,
                          val content: String,
                          val distance: Double)
