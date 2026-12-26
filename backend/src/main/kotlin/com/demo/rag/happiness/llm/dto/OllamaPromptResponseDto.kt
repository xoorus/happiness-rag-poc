package com.demo.rag.happiness.llm.dto

import com.fasterxml.jackson.annotation.JsonProperty

// Les durées d'Ollama sont en nanosecondes
data class OllamaPromptResponseDto(
    val message: OllamaMessageDto?,
    @param:JsonProperty("done_reason") val doneReason: String? = null,
    @param:JsonProperty("load_duration") val loadDuration: Long? = null,
    @param:JsonProperty("prompt_eval_duration") val promptEvalDuration: Long? = null,
    @param:JsonProperty("eval_duration") val evalDuration: Long? = null,
    @param:JsonProperty("prompt_eval_count") val promptEvalCount: Long? = null,
    @param:JsonProperty("prompt_eval_cached_count") val promptEvalCachedCount: Long? = null,
    @param:JsonProperty("eval_count") val evalCount: Long? = null,
)
