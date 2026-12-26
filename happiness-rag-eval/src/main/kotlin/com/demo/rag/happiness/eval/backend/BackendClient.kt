package com.demo.rag.happiness.eval.backend

import com.demo.rag.happiness.eval.BackendCallException
import com.demo.rag.happiness.eval.draft.DraftResult
import com.demo.rag.happiness.eval.search.SearchResult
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
    private val onlyProfiles: List<String> = emptyList(),
) {
    fun reindex() {
        val request =
            HttpRequest
                .newBuilder(URI.create("$baseUrl/reindex"))
                .timeout(REINDEX_TIMEOUT)
                .POST(HttpRequest.BodyPublishers.noBody())
                .build()
        send(request, "POST /reindex")
    }

    fun profiles(): List<String> {
        val request =
            HttpRequest
                .newBuilder(URI.create("$baseUrl/search/profiles"))
                .timeout(SEARCH_TIMEOUT)
                .GET()
                .build()
        val available: List<String> = jsonMapper.readValue(send(request, "GET /search/profiles"))
        val unknown = onlyProfiles - available.toSet()
        if (unknown.isNotEmpty()) {
            throw BackendCallException("Recherches inconnues du backend : $unknown (disponibles : $available)")
        }
        return onlyProfiles.ifEmpty { available }
    }

    fun search(
        question: String,
        profile: String,
        limit: Int,
    ): List<SearchResult> {
        val encodedQuestion = URLEncoder.encode(question, StandardCharsets.UTF_8)
        val encodedProfile = URLEncoder.encode(profile, StandardCharsets.UTF_8)
        val request =
            HttpRequest
                .newBuilder(URI.create("$baseUrl/search?question=$encodedQuestion&profile=$encodedProfile&limit=$limit"))
                .timeout(SEARCH_TIMEOUT)
                .GET()
                .build()
        return jsonMapper.readValue(send(request, "GET /search"))
    }

    fun draft(
        question: String,
        profile: String,
        limit: Int,
    ): DraftResult {
        val body = jsonMapper.writeValueAsString(mapOf("question" to question, "profile" to profile, "limit" to limit))
        val request =
            HttpRequest
                .newBuilder(URI.create("$baseUrl/drafts"))
                .timeout(DRAFT_TIMEOUT)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build()
        return jsonMapper.readValue(send(request, "POST /drafts"))
    }

    private fun send(
        request: HttpRequest,
        endpoint: String,
    ): String {
        val response =
            try {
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

        // The LLM writes a whole email, and may first have to be loaded in memory
        val DRAFT_TIMEOUT: Duration = Duration.ofMinutes(2)
    }
}
