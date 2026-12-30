package com.demo.rag.happiness.llm

import com.demo.rag.happiness.llm.dto.VllmChatRequestDto
import com.demo.rag.happiness.llm.dto.VllmChatResponseDto
import com.demo.rag.happiness.llm.dto.VllmMessageDto
import org.springframework.beans.factory.annotation.Value
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.client.RestClientException
import java.time.Duration

/** Same role as [OllamaLlmClient], for a vLLM server. Chosen with `llm.engine=vllm`. */
@Service
@ConditionalOnProperty(name = ["llm.engine"], havingValue = "vllm")
class VllmLlmClient(
    restClientBuilder: RestClient.Builder,
    @Value("\${vllm.url}") vllmUrl: String,
    @Value("\${vllm.chat-model}") private val chatModel: String,
    private val metrics: LlmMetrics,
) : LlmClient {
    private val restClient = restClientBuilder.baseUrl(vllmUrl).build()

    override val model = chatModel

    override fun prompt(
        systemPrompt: String,
        userMessage: String,
        call: LlmCall,
    ): String {
        require(systemPrompt.isNotBlank()) { "System prompt must not be blank" }
        require(userMessage.isNotBlank()) { "User message must not be blank" }

        val request =
            VllmChatRequestDto(
                model = chatModel,
                messages =
                    listOf(
                        VllmMessageDto(role = "system", content = systemPrompt),
                        VllmMessageDto(role = "user", content = userMessage),
                    ),
                temperature = TEMPERATURE,
                seed = SEED,
            )

        val start = System.nanoTime()
        val response =
            try {
                metrics.whileActive(chatModel, call) {
                    restClient
                        .post()
                        .uri("/v1/chat/completions")
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(request)
                        .retrieve()
                        .body(VllmChatResponseDto::class.java)
                }
            } catch (e: RestClientException) {
                throw LlmException("vLLM /v1/chat/completions call failed with model $chatModel", e)
            }

        // Recorded even when the answer is empty: the machine did the work
        response?.let { metrics.record(chatModel, call, Duration.ofNanos(System.nanoTime() - start), it.usage()) }

        val content =
            response
                ?.choices
                ?.firstOrNull()
                ?.message
                ?.content
        if (content.isNullOrBlank()) {
            throw LlmException("vLLM /v1/chat/completions returned no content with model $chatModel")
        }
        return content.trim()
    }

    // vLLM reports no duration per request: they are only in its own /metrics, as server-wide histograms
    private fun VllmChatResponseDto.usage() =
        LlmUsage(
            load = null,
            promptEval = null,
            generation = null,
            promptTokens = usage?.promptTokens,
            cachedPromptTokens = usage?.promptTokensDetails?.cachedTokens,
            outputTokens = usage?.completionTokens,
            doneReason = choices.firstOrNull()?.finishReason,
        )

    companion object {
        private const val TEMPERATURE = 0.0
        private const val SEED = 42
    }
}
