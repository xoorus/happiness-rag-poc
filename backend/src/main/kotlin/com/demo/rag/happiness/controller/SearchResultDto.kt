package com.demo.rag.happiness.controller

import com.demo.rag.happiness.profile.SearchHit

data class SearchResultDto(val documentId: String,
                           val headings: List<String>,
                           val content: String,
                           val distance: Double,
                           val score: Double?) {
    companion object {
        fun from(hit: SearchHit): SearchResultDto {
            return SearchResultDto(
                hit.chunk.documentId,
                hit.chunk.headings,
                hit.chunk.content,
                hit.chunk.distance,
                hit.score,
            )
        }
    }
}
