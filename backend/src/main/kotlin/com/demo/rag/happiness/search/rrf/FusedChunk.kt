package com.demo.rag.happiness.search.rrf

import com.demo.rag.happiness.vectorstore.RetrievedChunk

data class FusedChunk(
    val chunk: RetrievedChunk,
    val score: Double,
)
