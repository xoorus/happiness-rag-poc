package com.demo.rag.happiness.ingestion

import org.springframework.stereotype.Service

@Service
class SectionChunking : ChunkMethod {
    override fun chunk(
        documentId: String,
        content: String,
    ): ChunkedDocument {
        val documentTitle = retrieveDocumentTitle(documentId, content)
        return ChunkedDocument(documentTitle, split(documentId, content))
    }

    private fun retrieveDocumentTitle(
        documentId: String,
        content: String,
    ): String {
        val titleLine =
            content.lines().firstOrNull { DOCUMENT_TITLE.matches(it) }
                ?: throw IllegalArgumentException("Document $documentId sans titre (ligne \"# …\" absente)")
        return titleLine.removePrefix("# ").trim()
    }

    internal fun split(
        documentId: String,
        markdown: String,
    ): List<Chunk> {
        val chunks = mutableListOf<Chunk>()
        // Pile des titres en cours : headings[0] = titre ##, headings[1] = titre ###, etc.
        // Vide avant le premier ## : on est alors dans l'introduction du document.
        val headings = mutableListOf<String>()
        val currentLines = mutableListOf<String>()

        fun closeCurrentSection() {
            val content = currentLines.joinToString("\n").trim()
            // Une section sans texte (titre seul, introduction vide) n'apporte rien à la recherche
            if (content.isNotEmpty()) {
                // toList() : copie de la pile, sinon toutes les sections partageraient la même liste
                chunks.add(Chunk(documentId, headings.toList(), content))
            }
            currentLines.clear()
        }

        for (line in markdown.lines()) {
            // "# Titre" : titre du document, pas du contenu
            if (DOCUMENT_TITLE.matches(line)) continue

            val heading = HEADING.matchEntire(line)
            if (heading != null) {
                closeCurrentSection()
                val level = heading.groupValues[1].length // 2 pour ##, 3 pour ###
                val depth = level - 2 // place du titre dans la pile
                // Couper la pile : on ne garde que les titres de niveau supérieur
                if (headings.size > depth) {
                    headings.subList(depth, headings.size).clear()
                }
                headings.add(heading.groupValues[2].trim())
            } else {
                currentLines.add(line)
            }
        }
        closeCurrentSection()

        return chunks
    }

    private companion object {
        val DOCUMENT_TITLE = Regex("^# .+$")

        // Titres de niveau 2 à 6
        val HEADING = Regex("^(#{2,6}) (.+)$")
    }
}
