package com.demo.rag.happiness.eval.backend

/** What the evaluation runs against. Two modes: a fresh Docker stack, or a backend already running. */
interface BackendStack {
    /** Starts whatever is needed and returns the base URL of the backend API (e.g. http://localhost:8081/api). */
    fun start(): String

    fun stop()
}

/** Fast iteration: evaluate a backend you already started yourself. Nothing to start, nothing to stop. */
class ExternalBackend(
    private val backendUrl: String,
) : BackendStack {
    override fun start(): String {
        println("▶ Backend externe : $backendUrl (aucun conteneur démarré)")
        return backendUrl
    }

    override fun stop() = Unit
}

/** Reproducible run: fresh postgres + backend image, started and removed by the evaluation. */
class DockerStack : BackendStack {
    override fun start(): String {
        println("▶ Démarrage de la pile (postgres + backend)")
        println("  (à venir : Testcontainers)")
        return "http://localhost:8081/api"
    }

    override fun stop() {
        println("▶ Arrêt de la pile")
        println("  (à venir : Testcontainers)")
    }
}
