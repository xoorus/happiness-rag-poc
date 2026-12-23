package com.demo.rag.happiness.llm

import com.demo.rag.happiness.llm.dto.OllamaMessageDto
import com.demo.rag.happiness.llm.dto.OllamaOptionsDto
import com.demo.rag.happiness.llm.dto.OllamaPromptRequestDto
import com.demo.rag.happiness.llm.dto.OllamaPromptResponseDto
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.client.RestClientException

@Service
class OllamaLlmClient(
    restClientBuilder: RestClient.Builder,
    @Value("\${ollama.url}") ollamaUrl: String,
    @Value("\${ollama.chat-model}") private val chatModel: String,
) : LlmClient {
    private val restClient = restClientBuilder.baseUrl(ollamaUrl).build()

    override fun prompt(
        systemPrompt: String,
        userMessage: String,
    ): String {
        require(systemPrompt.isNotBlank()) { "System prompt must not be blank" }
        require(userMessage.isNotBlank()) { "User message must not be blank" }

        val request =
            OllamaPromptRequestDto(
                model = chatModel,
                messages =
                    listOf(
                        OllamaMessageDto(role = "system", content = systemPrompt),
                        OllamaMessageDto(role = "user", content = userMessage),
                    ),
                options = OllamaOptionsDto(temperature = TEMPERATURE, seed = SEED, numCtx = CONTEXT_WINDOW),
            )

        val response =
            try {
                restClient
                    .post()
                    .uri("/api/chat")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(request)
                    .retrieve()
                    .body(OllamaPromptResponseDto::class.java)
            } catch (e: RestClientException) {
                throw LlmException("Ollama /api/chat call failed with model $chatModel", e)
            }

        val content = response?.message?.content
        if (content.isNullOrBlank()) {
            throw LlmException("Ollama /api/chat returned no content with model $chatModel")
        }
        return content.trim()
    }

    companion object {
        private const val TEMPERATURE = 0.0
        private const val SEED = 42
        private const val CONTEXT_WINDOW = 8192
    }
}
