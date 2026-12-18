package com.demo.rag.happiness.search

import com.demo.rag.happiness.vectorstore.RetrievedChunk

interface ReciprocalRankFusion {

    fun merge(resultLists: List<List<RetrievedChunk>>, limit: Long): List<FusedChunk>

}
