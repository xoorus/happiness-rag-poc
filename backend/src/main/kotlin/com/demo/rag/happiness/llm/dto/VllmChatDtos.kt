package com.demo.rag.happiness.llm.dto

import com.fasterxml.jackson.annotation.JsonProperty

// API compatible OpenAI, servie par vLLM. La longueur de contexte se règle au lancement du serveur
data class VllmChatRequestDto(
    val model: String,
    val messages: List<VllmMessageDto>,
    val temperature: Double,
    val seed: Int,
    val stream: Boolean = false,
)

data class VllmMessageDto(
    val role: String,
    val content: String?,
)

data class VllmChatResponseDto(
    val choices: List<VllmChoiceDto> = emptyList(),
    val usage: VllmUsageDto? = null,
)

data class VllmChoiceDto(
    val message: VllmMessageDto?,
    @param:JsonProperty("finish_reason") val finishReason: String? = null,
)

data class VllmUsageDto(
    @param:JsonProperty("prompt_tokens") val promptTokens: Long? = null,
    @param:JsonProperty("completion_tokens") val completionTokens: Long? = null,
    // Présent seulement si le serveur est lancé avec --enable-prompt-tokens-details
    @param:JsonProperty("prompt_tokens_details") val promptTokensDetails: VllmPromptTokensDetailsDto? = null,
)

data class VllmPromptTokensDetailsDto(
    @param:JsonProperty("cached_tokens") val cachedTokens: Long? = null,
)
