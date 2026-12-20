package com.demo.rag.happiness.search.rrf

import com.demo.rag.happiness.vectorstore.RetrievedChunk

interface ReciprocalRankFusion {
    fun merge(
        resultLists: List<List<RetrievedChunk>>,
        limit: Long,
    ): List<FusedChunk>
}
