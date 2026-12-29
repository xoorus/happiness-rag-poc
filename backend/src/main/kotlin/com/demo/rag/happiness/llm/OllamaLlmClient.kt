package com.demo.rag.happiness.llm

import com.demo.rag.happiness.llm.dto.OllamaMessageDto
import com.demo.rag.happiness.llm.dto.OllamaOptionsDto
import com.demo.rag.happiness.llm.dto.OllamaPromptRequestDto
import com.demo.rag.happiness.llm.dto.OllamaPromptResponseDto
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.client.RestClientException
import java.time.Duration

/** The default engine. */
@Service
@ConditionalOnProperty(name = ["llm.engine"], havingValue = "ollama", matchIfMissing = true)
class OllamaLlmClient(
    restClientBuilder: RestClient.Builder,
    @Value("\${ollama.url}") ollamaUrl: String,
    @Value("\${ollama.chat-model}") private val chatModel: String,
    private val metrics: LlmMetrics,
) : LlmClient {
    private val restClient = restClientBuilder.baseUrl(ollamaUrl).build()

    override val model = chatModel

    override fun prompt(
        systemPrompt: String,
        userMessage: String,
        call: LlmCall,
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

        val start = System.nanoTime()
        val response =
            try {
                metrics.whileActive(chatModel, call) {
                    restClient
                        .post()
                        .uri("/api/chat")
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(request)
                        .retrieve()
                        .body(OllamaPromptResponseDto::class.java)
                }
            } catch (e: RestClientException) {
                throw LlmException("Ollama /api/chat call failed with model $chatModel", e)
            }

        // Recorded even when the answer is empty: the machine did the work
        response?.let { metrics.record(chatModel, call, Duration.ofNanos(System.nanoTime() - start), it.usage()) }

        val content = response?.message?.content
        if (content.isNullOrBlank()) {
            throw LlmException("Ollama /api/chat returned no content with model $chatModel")
        }
        return content.trim()
    }

    private fun OllamaPromptResponseDto.usage() =
        LlmUsage(
            load = loadDuration?.let(Duration::ofNanos),
            promptEval = promptEvalDuration?.let(Duration::ofNanos),
            generation = evalDuration?.let(Duration::ofNanos),
            promptTokens = promptEvalCount,
            cachedPromptTokens = promptEvalCachedCount,
            outputTokens = evalCount,
            doneReason = doneReason,
        )

    companion object {
        private const val TEMPERATURE = 0.0
        private const val SEED = 42
        private const val CONTEXT_WINDOW = 8192
    }
}
