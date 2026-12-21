package com.demo.rag.happiness.ingestion

class FixedSizeChunking(
    private val sizeInChars: Int,
    private val overlapInChars: Int,
) : ChunkMethod {
    init {
        require(sizeInChars > 0) { "La taille doit être positive" }
        require(overlapInChars in 0 until sizeInChars) { "Le chevauchement doit être positif et inférieur à la taille" }
    }

    override fun chunk(
        documentId: String,
        content: String,
    ): ChunkedDocument = ChunkedDocument(documentTitle(documentId, content), split(documentId, content))

    private fun split(
        documentId: String,
        markdown: String,
    ): List<Chunk> {
        val text =
            markdown
                .lines()
                .filterNot { DOCUMENT_TITLE.matches(it) || HEADING.matches(it) }
                .joinToString("\n")
                .trim()
        return cut(text).map { Chunk(documentId, emptyList(), it) }
    }

    internal fun cut(text: String): List<String> {
        val pieces = mutableListOf<String>()
        var start = 0
        while (start < text.length) {
            val end = cutPoint(text, start)
            pieces.add(text.substring(start, end).trim())
            if (end == text.length) break
            start = nextStart(text, start, end)
        }
        return pieces
    }

    private fun nextStart(
        text: String,
        start: Int,
        end: Int,
    ): Int {
        // start + 1 : la boucle avance toujours, même si le passage est plus court que le chevauchement
        val overlapStart =
            (maxOf(end - overlapInChars, start + 1) until end)
                .firstOrNull { !text[it].isWhitespace() && text[it - 1].isWhitespace() }
        // Un passage qui ne dépasserait pas le précédent ne ferait que le répéter
        if (overlapStart != null && cutPoint(text, overlapStart) > end) return overlapStart

        var next = end
        while (next < text.length && text[next].isWhitespace()) next++
        return next
    }

    private fun cutPoint(
        text: String,
        start: Int,
    ): Int {
        val limit = start + sizeInChars
        if (limit >= text.length) return text.length
        return (limit downTo start + 1).firstOrNull { text[it].isWhitespace() } ?: limit
    }
}
