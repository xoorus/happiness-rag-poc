package com.demo.rag.happiness.eval

import tools.jackson.databind.ObjectMapper
import tools.jackson.module.kotlin.readValue
import java.io.IOException
import java.net.URI
import java.net.URLEncoder
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.nio.charset.StandardCharsets
import java.time.Duration

/** Calls the backend HTTP API, like any other client would. */
class BackendClient(
    private val baseUrl: String,
    private val httpClient: HttpClient,
    private val jsonMapper: ObjectMapper,
) {

    fun reindex() {
        val request = HttpRequest.newBuilder(URI.create("$baseUrl/reindex"))
            .timeout(REINDEX_TIMEOUT)
            .POST(HttpRequest.BodyPublishers.noBody())
            .build()
        send(request, "POST /reindex")
    }

    fun profiles(): List<String> {
        val request = HttpRequest.newBuilder(URI.create("$baseUrl/search/profiles"))
            .timeout(SEARCH_TIMEOUT)
            .GET()
            .build()
        return jsonMapper.readValue(send(request, "GET /search/profiles"))
    }

    fun search(question: String, profile: String, limit: Int): List<SearchResult> {
        val encodedQuestion = URLEncoder.encode(question, StandardCharsets.UTF_8)
        val encodedProfile = URLEncoder.encode(profile, StandardCharsets.UTF_8)
        val request = HttpRequest.newBuilder(URI.create("$baseUrl/search?question=$encodedQuestion&profile=$encodedProfile&limit=$limit"))
            .timeout(SEARCH_TIMEOUT)
            .GET()
            .build()
        return jsonMapper.readValue(send(request, "GET /search"))
    }

    private fun send(request: HttpRequest, endpoint: String): String {
        val response = try {
            httpClient.send(request, HttpResponse.BodyHandlers.ofString())
        } catch (e: IOException) {
            throw BackendCallException("$endpoint : backend injoignable sur $baseUrl", e)
        }
        if (response.statusCode() !in 200..299) {
            throw BackendCallException("$endpoint : le backend a répondu HTTP ${response.statusCode()}")
        }
        return response.body()
    }

    private companion object {
        // Reindexing embeds every chunk through Ollama: much slower than a single search
        val REINDEX_TIMEOUT: Duration = Duration.ofMinutes(3)
        val SEARCH_TIMEOUT: Duration = Duration.ofSeconds(30)
    }
}
