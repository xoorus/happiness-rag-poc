package com.demo.rag.happiness.llm

import com.sun.net.httpserver.HttpServer
import org.junit.jupiter.api.Test
import org.springframework.web.client.RestClient
import java.net.InetSocketAddress
import kotlin.test.assertNull

/** A real server, because the fake one of the client tests never sees the protocol headers. */
class VllmHttpConfigTest {
    @Test
    fun `no upgrade to HTTP 2 is offered to vLLM`() {
        var upgrade: String? = "no request received"
        val server = HttpServer.create(InetSocketAddress("127.0.0.1", 0), 0)
        server.createContext("/") { exchange ->
            upgrade = exchange.requestHeaders.getFirst("Upgrade")
            exchange.sendResponseHeaders(200, -1)
            exchange.close()
        }
        server.start()
        try {
            val builder = RestClient.builder()
            VllmHttpConfig().http11Only().customize(builder)

            builder
                .build()
                .post()
                .uri("http://127.0.0.1:${server.address.port}/")
                .body("{}")
                .retrieve()
                .toBodilessEntity()
        } finally {
            server.stop(0)
        }

        assertNull(upgrade)
    }
}
