package com.demo.rag.happiness.rrf

import com.demo.rag.happiness.retrieval.RetrievedChunk

interface ReciprocalRankFusion {

    fun merge(resultLists: List<List<RetrievedChunk>>, limit: Long): List<FusedChunk>

}
