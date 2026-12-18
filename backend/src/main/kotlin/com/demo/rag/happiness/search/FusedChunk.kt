package com.demo.rag.happiness.search

import com.demo.rag.happiness.vectorstore.RetrievedChunk

data class FusedChunk(val chunk: RetrievedChunk, val score: Double)
