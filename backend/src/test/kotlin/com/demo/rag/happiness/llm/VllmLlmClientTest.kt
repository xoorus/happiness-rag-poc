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
import org.springframework.test.web.client.response.MockRestResponseCreators.withServerError
import org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess
import org.springframework.web.client.RestClient
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class VllmLlmClientTest {
    private lateinit var server: MockRestServiceServer
    private lateinit var client: VllmLlmClient
    private val registry = SimpleMeterRegistry()

    @BeforeEach
    fun setUp() {
        val builder = RestClient.builder()
        server = MockRestServiceServer.bindTo(builder).build()
        client =
            VllmLlmClient(
                restClientBuilder = builder,
                vllmUrl = VLLM_URL,
                chatModel = MODEL,
                metrics = LlmMetrics(registry),
            )
    }

    @Test
    fun `prompt sends both messages with the same sampling as Ollama and returns the answer`() {
        server
            .expect(requestTo(ENDPOINT))
            .andExpect(method(HttpMethod.POST))
            .andExpect(
                content().json(
                    """
                    {
                      "model": "$MODEL",
                      "stream": false,
                      "temperature": 0.0,
                      "seed": 42,
                      "messages": [
                        { "role": "system", "content": "Reformule la question." },
                        { "role": "user", "content": "La perceuse ne démarre pas." }
                      ]
                    }
                    """,
                ),
            ).andRespond(withSuccess(answer("  Produit défectueux ?  "), MediaType.APPLICATION_JSON))

        val answer = client.prompt("Reformule la question.", "La perceuse ne démarre pas.", CALL)

        assertEquals("Produit défectueux ?", answer)
        server.verify()
    }

    @Test
    fun `prompt records the tokens and the finish reason, and no duration`() {
        server.expect(requestTo(ENDPOINT)).andRespond(
            withSuccess(
                """
                {
                  "choices": [{"message": {"role": "assistant", "content": "ok"}, "finish_reason": "length"}],
                  "usage": {
                    "prompt_tokens": 1729,
                    "completion_tokens": 235,
                    "prompt_tokens_details": {"cached_tokens": 1728}
                  }
                }
                """,
                MediaType.APPLICATION_JSON,
            ),
        )

        client.prompt("Reformule la question.", "La perceuse ne démarre pas.", CALL)

        assertEquals(1729.0, tokens("prompt"))
        assertEquals(1728.0, tokens("prompt_cached"))
        assertEquals(235.0, tokens("output"))
        val cutShort =
            registry
                .get("llm.completions")
                .tags("done_reason", "length")
                .counter()
                .count()
        assertEquals(1.0, cutShort)
        assertEquals(1, registry.get("llm.call").timer().count())
        assertNull(registry.find("llm.generation").timer())
    }

    @Test
    fun `a server error becomes an LlmException and is not left active`() {
        server.expect(requestTo(ENDPOINT)).andRespond(withServerError())

        assertFailsWith<LlmException> {
            client.prompt("Reformule la question.", "La perceuse ne démarre pas.", CALL)
        }

        val active =
            registry
                .get("llm.active")
                .tags("model", MODEL)
                .longTaskTimer()
                .activeTasks()
        assertEquals(0, active)
    }

    @Test
    fun `an empty answer is an error`() {
        server.expect(requestTo(ENDPOINT)).andRespond(withSuccess(answer(" "), MediaType.APPLICATION_JSON))

        assertFailsWith<LlmException> {
            client.prompt("Reformule la question.", "La perceuse ne démarre pas.", CALL)
        }
    }

    private fun answer(content: String) = """{"choices": [{"message": {"role": "assistant", "content": "$content"}}]}"""

    private fun tokens(kind: String): Double =
        registry
            .get("llm.tokens")
            .tags("kind", kind)
            .counter()
            .count()

    companion object {
        private const val VLLM_URL = "http://vllm.test"
        private const val ENDPOINT = "$VLLM_URL/v1/chat/completions"
        private const val MODEL = "test-model"
        private val CALL = LlmCall("baseline", LlmOperation.DRAFT)
    }
}
