package com.demo.rag.happiness.controller

import com.demo.rag.happiness.profile.SearchProfileService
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
    private val searchProfileService: SearchProfileService,
) {

    @GetMapping
    fun search(
        @RequestParam @NotBlank @Size(max = 1000) question: String,
        @RequestParam(defaultValue = "5") @Min(1) @Max(20) limit: Long,
        @RequestParam(defaultValue = "multiquery-rrf") profile: String,
    ): List<SearchResultDto> {
        return searchProfileService.search(profile, question, limit).map { SearchResultDto.from(it) }
    }

    @GetMapping("/profiles")
    fun profiles(): List<String> = searchProfileService.profiles()

}