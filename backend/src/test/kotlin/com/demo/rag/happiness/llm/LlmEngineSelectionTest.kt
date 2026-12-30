package com.demo.rag.happiness.llm

import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.simple.SimpleMeterRegistry
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.runner.ApplicationContextRunner
import org.springframework.web.client.RestClient
import kotlin.test.assertIs

class LlmEngineSelectionTest {
    private val runner =
        ApplicationContextRunner()
            .withBean(RestClient.Builder::class.java, { RestClient.builder() })
            .withBean(MeterRegistry::class.java, { SimpleMeterRegistry() })
            .withUserConfiguration(LlmMetrics::class.java, OllamaLlmClient::class.java, VllmLlmClient::class.java)
            .withPropertyValues(
                "ollama.url=http://ollama.test",
                "ollama.chat-model=a",
                "vllm.url=http://vllm.test",
                "vllm.chat-model=b",
            )

    @Test
    fun `Ollama answers when no engine is chosen`() {
        runner.run { assertIs<OllamaLlmClient>(it.getBean(LlmClient::class.java)) }
    }

    @Test
    fun `vLLM answers when it is chosen`() {
        runner.withPropertyValues("llm.engine=vllm").run { assertIs<VllmLlmClient>(it.getBean(LlmClient::class.java)) }
    }
}
