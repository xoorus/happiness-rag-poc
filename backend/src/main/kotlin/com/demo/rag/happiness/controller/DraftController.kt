package com.demo.rag.happiness.controller

import com.demo.rag.happiness.generation.AnswerGenerationService
import com.demo.rag.happiness.generation.Draft
import jakarta.validation.Valid
import jakarta.validation.constraints.Max
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

data class DraftRequestDto(
    @field:NotBlank @field:Size(max = 4000) val question: String,
    val profile: String = "baseline",
    @field:Min(1) @field:Max(20) val limit: Long = 5,
)

// POST : le message du client ne doit pas finir dans l'URL ni dans les journaux d'accès
@RestController
@RequestMapping("/drafts")
class DraftController(
    private val answerGenerationService: AnswerGenerationService,
) {
    @PostMapping
    fun draft(
        @Valid @RequestBody request: DraftRequestDto,
    ): Draft = answerGenerationService.draft(request.question, request.profile, request.limit)
}
