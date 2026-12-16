package com.demo.rag.happiness.controller

import com.demo.rag.happiness.rrf.FusedChunk

data class SearchResultDto(val documentId: String,
                           val headings: List<String>,
                           val content: String,
                           val distance: Double,
                           val score: Double) {
    companion object {
        fun from(fusedChunk: FusedChunk): SearchResultDto {
            return SearchResultDto(
                fusedChunk.chunk.documentId,
                fusedChunk.chunk.headings,
                fusedChunk.chunk.content,
                fusedChunk.chunk.distance,
                fusedChunk.score,
            )
        }
    }
}
