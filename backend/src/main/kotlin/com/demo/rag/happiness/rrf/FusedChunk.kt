package com.demo.rag.happiness.rrf

import com.demo.rag.happiness.retrieval.RetrievedChunk

data class FusedChunk(val chunk: RetrievedChunk, val score: Double)
