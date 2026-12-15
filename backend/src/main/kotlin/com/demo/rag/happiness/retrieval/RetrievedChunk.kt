package com.demo.rag.happiness.vectorstore

data class RetrievedChunk(val documentId: String,
                          val headings: List<String>,
                          val content: String,
                          val distance: Double)
