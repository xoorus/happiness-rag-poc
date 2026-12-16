package com.demo.rag.happiness.llm.dto

data class OllamaPromptRequestDto(
    val model: String,
    val messages: List<OllamaMessageDto>,
    val options: OllamaOptionsDto,
    val stream: Boolean = false,
    val think: Boolean = false,
)
