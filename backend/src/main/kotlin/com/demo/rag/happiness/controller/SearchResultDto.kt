package com.demo.rag.happiness.controller

import com.demo.rag.happiness.retrieval.RetrievedChunk

data class SearchResultDto(val documentId: String,
                           val headings: List<String>,
                           val content: String,
                           val distance: Double) {
    companion object {
        fun from(retrievedChunk: RetrievedChunk): SearchResultDto {
            return SearchResultDto(
                retrievedChunk.documentId,
                retrievedChunk.headings,
                retrievedChunk.content,
                retrievedChunk.distance
            )
        }
    }
}
