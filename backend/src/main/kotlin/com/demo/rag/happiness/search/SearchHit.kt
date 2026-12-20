package com.demo.rag.happiness.search

import com.demo.rag.happiness.vectorstore.RetrievedChunk

data class SearchHit(
    val chunk: RetrievedChunk,
    val score: Double?,
)
