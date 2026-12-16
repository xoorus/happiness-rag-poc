package com.demo.rag.happiness.controller

import com.demo.rag.happiness.multiquery.MultiQueryService
import com.demo.rag.happiness.retrieval.RetrievalService
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/search")
class SearchController(
    private val multiQueryService: MultiQueryService,
) {

    @GetMapping
    fun search(
        @RequestParam @NotBlank @Size(max = 1000) question: String,
        @RequestParam(defaultValue = "5") @Min(1) @Max(20) limit: Long,
    ): List<SearchResultDto> {
        return multiQueryService.search(question, limit).map { SearchResultDto.from(it) }
    }

}