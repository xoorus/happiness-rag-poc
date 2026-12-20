package com.demo.rag.happiness.llm.dto

import com.fasterxml.jackson.annotation.JsonProperty

data class OllamaOptionsDto(
    val temperature: Double,
    val seed: Int,
    // Fenêtre de contexte : au-delà, Ollama tronque le prompt sans erreur
    @get:JsonProperty("num_ctx") val numCtx: Int,
)
