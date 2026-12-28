package com.demo.rag.happiness.llm

import io.micrometer.core.instrument.simple.SimpleMeterRegistry
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.springframework.http.HttpMethod
import org.springframework.http.MediaType
import org.springframework.test.web.client.MockRestServiceServer
import org.springframework.test.web.client.match.MockRestRequestMatchers.content
import org.springframework.test.web.client.match.MockRestRequestMatchers.method
import org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo
import org.springframework.test.web.client.response.MockRestResponseCreators.withException
import org.springframework.test.web.client.response.MockRestResponseCreators.withServerError
import org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess
import org.springframework.web.client.HttpServerErrorException
import org.springframework.web.client.ResourceAccessException
import org.springframework.web.client.RestClient
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs

class OllamaLlmClientTest {
    private lateinit var server: MockRestServiceServer
    private lateinit var client: OllamaLlmClient
    private val registry = SimpleMeterRegistry()

    @BeforeEach
    fun setUp() {
        val builder = RestClient.builder()
        server = MockRestServiceServer.bindTo(builder).build()
        client =
            OllamaLlmClient(
                restClientBuilder = builder,
                ollamaUrl = OLLAMA_URL,
                chatModel = MODEL,
                metrics = LlmMetrics(registry),
            )
    }

    @Test
    fun `a call is counted as active only while Ollama has not answered`() {
        var activeDuringCall = 0
        server.expect(requestTo("$OLLAMA_URL/api/chat")).andRespond { request ->
            activeDuringCall = activeCalls()
            withSuccess("""{"message": {"role": "assistant", "content": "Oui."}}""", MediaType.APPLICATION_JSON)
                .createResponse(request)
        }

        client.prompt("Reformule la question.", "La perceuse ne démarre pas.", CALL)

        assertEquals(1, activeDuringCall)
        assertEquals(0, activeCalls())
    }

    @Test
    fun `a failed call is not left active`() {
        server.expect(requestTo("$OLLAMA_URL/api/chat")).andRespond(withServerError())

        assertFailsWith<LlmException> {
            client.prompt("Reformule la question.", "La perceuse ne démarre pas.", CALL)
        }

        assertEquals(0, activeCalls())
    }

    private fun activeCalls(): Int =
        registry
            .get("llm.active")
            .tags("model", MODEL, "profile", CALL.profile, "operation", CALL.operation.label)
            .longTaskTimer()
            .activeTasks()

    @Test
    fun `prompt sends the system prompt and the user message and returns the answer`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andExpect(method(HttpMethod.POST))
            .andExpect(
                content().json(
                    """
                    {
                      "model": "$MODEL",
                      "stream": false,
                      "think": false,
                      "options": { "temperature": 0.0, "seed": 42, "num_ctx": 8192 },
                      "messages": [
                        { "role": "system", "content": "Reformule la question." },
                        { "role": "user", "content": "La perceuse ne démarre pas." }
                      ]
                    }
                    """,
                ),
            ).andRespond(
                withSuccess(
                    """{"message": {"role": "assistant", "content": "  Produit défectueux à la livraison ?\n"}}""",
                    MediaType.APPLICATION_JSON,
                ),
            )

        val answer = client.prompt("Reformule la question.", "La perceuse ne démarre pas.", CALL)

        assertEquals("Produit défectueux à la livraison ?", answer)
        server.verify()
    }

    @Test
    fun `prompt records the durations and tokens reported by Ollama`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andRespond(
                withSuccess(
                    """
                    {
                      "message": {"role": "assistant", "content": "ok"},
                      "done_reason": "length",
                      "load_duration": 2000000000,
                      "prompt_eval_duration": 500000000,
                      "eval_duration": 4000000000,
                      "prompt_eval_count": 1729,
                      "prompt_eval_cached_count": 1728,
                      "eval_count": 235
                    }
                    """,
                    MediaType.APPLICATION_JSON,
                ),
            )

        client.prompt("Reformule la question.", "question", CALL)

        fun seconds(name: String) = registry.get(name).timer().totalTime(TimeUnit.SECONDS)

        fun tokens(kind: String) =
            registry
                .get("llm.tokens")
                .tags("kind", kind, "profile", "baseline", "operation", "draft")
                .counter()
                .count()
        assertEquals(2.0, seconds("llm.load"))
        assertEquals(0.5, seconds("llm.prompt.eval"))
        assertEquals(4.0, seconds("llm.generation"))
        assertEquals(1729.0, tokens("prompt"))
        assertEquals(1728.0, tokens("prompt_cached"))
        assertEquals(235.0, tokens("output"))
        assertEquals(
            1.0,
            registry
                .get("llm.completions")
                .tags("done_reason", "length")
                .counter()
                .count(),
        )
    }

    @Test
    fun `prompt rejects a blank user message without calling Ollama`() {
        assertFailsWith<IllegalArgumentException> { client.prompt("Reformule la question.", "  ", CALL) }

        server.verify()
    }

    @Test
    fun `prompt wraps an Ollama server error in an LlmException`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andRespond(withServerError())

        val exception = assertFailsWith<LlmException> { client.prompt("Reformule la question.", "question", CALL) }

        assertIs<HttpServerErrorException>(exception.cause)
        server.verify()
    }

    @Test
    fun `prompt wraps an unreachable Ollama in an LlmException`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andRespond(withException(IOException("Connection refused")))

        val exception = assertFailsWith<LlmException> { client.prompt("Reformule la question.", "question", CALL) }

        assertIs<ResourceAccessException>(exception.cause)
        server.verify()
    }

    @Test
    fun `prompt fails when Ollama returns an empty answer`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andRespond(
                withSuccess("""{"message": {"role": "assistant", "content": "   "}}""", MediaType.APPLICATION_JSON),
            )

        val exception = assertFailsWith<LlmException> { client.prompt("Reformule la question.", "question", CALL) }

        assertEquals("Ollama /api/chat returned no content with model $MODEL", exception.message)
        server.verify()
    }

    @Test
    fun `prompt fails when Ollama returns an empty body`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andRespond(withSuccess())

        assertFailsWith<LlmException> { client.prompt("Reformule la question.", "question", CALL) }

        server.verify()
    }

    companion object {
        private const val OLLAMA_URL = "http://ollama.test"
        private const val MODEL = "qwen3:8b"
        private val CALL = LlmCall("baseline", LlmOperation.DRAFT)
    }
}
