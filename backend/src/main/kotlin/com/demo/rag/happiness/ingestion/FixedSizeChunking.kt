package com.demo.rag.happiness.ingestion

/** Cuts the text every [sizeInChars] characters at most, ignoring its structure. */
class FixedSizeChunking(
    private val sizeInChars: Int,
    private val overlapInChars: Int,
) : ChunkMethod {
    init {
        require(sizeInChars > 0) { "La taille doit être positive" }
        // Refusé plutôt qu'ignoré en silence tant que le chevauchement n'est pas écrit
        require(overlapInChars == 0) { "Le chevauchement n'est pas encore géré" }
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
        val chunks = mutableListOf<Chunk>()
        var start = 0
        while (start < text.length) {
            val end = cutPoint(text, start)
            chunks.add(Chunk(documentId, emptyList(), text.substring(start, end).trim()))
            start = end

            while (start < text.length && text[start].isWhitespace()) start++
        }
        return chunks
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
