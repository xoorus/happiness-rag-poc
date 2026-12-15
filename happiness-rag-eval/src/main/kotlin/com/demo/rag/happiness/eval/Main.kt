package com.demo.rag.happiness.eval

import java.net.http.HttpClient
import kotlin.system.exitProcess

private val OLLAMA_URL = System.getenv("OLLAMA_URL") ?: "http://localhost:11434"
private val EMBEDDING_MODEL = System.getenv("EMBEDDING_MODEL") ?: "embeddinggemma:300m"

fun main(args: Array<String>) {
    val exitCode = try {
        runEvaluation(EvalOptions.parse(args))
        0
    } catch (e: InvalidOptionException) {
        System.err.println("✖ ${e.message}")
        2
    } catch (e: PrerequisiteException) {
        System.err.println("✖ ${e.message}")
        1
    }
    exitProcess(exitCode)
}

private fun runEvaluation(options: EvalOptions) {
    val httpClient = HttpClient.newHttpClient()

    OllamaCheck(OLLAMA_URL, EMBEDDING_MODEL, httpClient).verify()

    val stack = options.externalBackendUrl?.let { ExternalBackend(it) } ?: DockerStack()
    try {
        val backendUrl = stack.start()
        Evaluation().run(backendUrl)
    } finally {
        stack.stop()
    }
}
