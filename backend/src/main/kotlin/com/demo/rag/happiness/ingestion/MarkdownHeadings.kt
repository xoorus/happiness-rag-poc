package com.demo.rag.happiness.ingestion

internal val DOCUMENT_TITLE = Regex("^# .+$")

// Titres de niveau 2 à 6
internal val HEADING = Regex("^(#{2,6}) (.+)$")

internal fun documentTitle(
    documentId: String,
    content: String,
): String {
    val titleLine =
        content.lines().firstOrNull { DOCUMENT_TITLE.matches(it) }
            ?: throw IllegalArgumentException("Document $documentId sans titre (ligne \"# …\" absente)")
    return titleLine.removePrefix("# ").trim()
}
