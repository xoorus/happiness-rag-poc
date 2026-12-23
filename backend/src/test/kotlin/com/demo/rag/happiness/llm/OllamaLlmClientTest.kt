package com.demo.rag.happiness.llm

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
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs

class OllamaLlmClientTest {
    private lateinit var server: MockRestServiceServer
    private lateinit var client: OllamaLlmClient

    @BeforeEach
    fun setUp() {
        val builder = RestClient.builder()
        server = MockRestServiceServer.bindTo(builder).build()
        client =
            OllamaLlmClient(
                restClientBuilder = builder,
                ollamaUrl = OLLAMA_URL,
                chatModel = MODEL,
            )
    }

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

        val answer = client.prompt("Reformule la question.", "La perceuse ne démarre pas.")

        assertEquals("Produit défectueux à la livraison ?", answer)
        server.verify()
    }

    @Test
    fun `prompt rejects a blank user message without calling Ollama`() {
        assertFailsWith<IllegalArgumentException> { client.prompt("Reformule la question.", "  ") }

        server.verify()
    }

    @Test
    fun `prompt wraps an Ollama server error in an LlmException`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andRespond(withServerError())

        val exception = assertFailsWith<LlmException> { client.prompt("Reformule la question.", "question") }

        assertIs<HttpServerErrorException>(exception.cause)
        server.verify()
    }

    @Test
    fun `prompt wraps an unreachable Ollama in an LlmException`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andRespond(withException(IOException("Connection refused")))

        val exception = assertFailsWith<LlmException> { client.prompt("Reformule la question.", "question") }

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

        val exception = assertFailsWith<LlmException> { client.prompt("Reformule la question.", "question") }

        assertEquals("Ollama /api/chat returned no content with model $MODEL", exception.message)
        server.verify()
    }

    @Test
    fun `prompt fails when Ollama returns an empty body`() {
        server
            .expect(requestTo("$OLLAMA_URL/api/chat"))
            .andRespond(withSuccess())

        assertFailsWith<LlmException> { client.prompt("Reformule la question.", "question") }

        server.verify()
    }

    companion object {
        private const val OLLAMA_URL = "http://ollama.test"
        private const val MODEL = "qwen3:8b"
    }
}
