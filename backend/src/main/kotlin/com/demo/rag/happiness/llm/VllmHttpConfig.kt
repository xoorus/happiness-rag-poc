package com.demo.rag.happiness.llm

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty
import org.springframework.boot.restclient.RestClientCustomizer
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.http.client.JdkClientHttpRequestFactory
import java.net.http.HttpClient

/**
 * vLLM's HTTP server only speaks HTTP/1.1. By default the Java client offers to upgrade a plain connection
 * to HTTP/2, and the server then loses the request body and answers 400 "Field required".
 */
@Configuration
@ConditionalOnProperty(name = ["llm.engine"], havingValue = "vllm")
class VllmHttpConfig {
    @Bean
    fun http11Only() =
        RestClientCustomizer { builder ->
            val httpClient = HttpClient.newBuilder().version(HttpClient.Version.HTTP_1_1).build()
            builder.requestFactory(JdkClientHttpRequestFactory(httpClient))
        }
}
