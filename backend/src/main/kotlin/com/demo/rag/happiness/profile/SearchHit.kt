package com.demo.rag.happiness.profile

import com.demo.rag.happiness.retrieval.RetrievedChunk

data class SearchHit(val chunk: RetrievedChunk, val score: Double?)
