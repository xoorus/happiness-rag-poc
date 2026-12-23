package com.demo.rag.happiness.eval.backend

import com.demo.rag.happiness.eval.PrerequisiteException
import java.io.IOException
import java.net.URI
import java.net.http.HttpClient
import java.net.http.HttpRequest
import java.net.http.HttpResponse
import java.time.Duration

/** Ollama runs on the host (GPU), outside the Docker stack: check it before starting anything. */
class OllamaCheck(
    private val ollamaUrl: String,
    private val embeddingModel: String,
    private val httpClient: HttpClient,
) {
    fun verify() {
        println("▶ Vérification d'Ollama ($ollamaUrl)")
        val installedModels = fetchInstalledModels()
        if (!installedModels.contains("\"name\":\"$embeddingModel\"")) {
            throw PrerequisiteException("Modèle $embeddingModel absent. Installe-le : ollama pull $embeddingModel")
        }
        println("  Ollama prêt, modèle $embeddingModel présent")
    }

    private fun fetchInstalledModels(): String {
        val request =
            HttpRequest
                .newBuilder(URI.create("$ollamaUrl/api/tags"))
                .timeout(Duration.ofSeconds(5))
                .GET()
                .build()
        val response =
            try {
                httpClient.send(request, HttpResponse.BodyHandlers.ofString())
            } catch (e: IOException) {
                throw PrerequisiteException("Ollama ne répond pas sur $ollamaUrl. Lance-le puis relance l'éval.", e)
            }
        if (response.statusCode() != 200) {
            throw PrerequisiteException("Ollama a répondu ${response.statusCode()} sur /api/tags")
        }
        return response.body()
    }
}
