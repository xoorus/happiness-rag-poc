package com.demo.rag.happiness.ingestion

/** One chunk per section, except for a section longer than [maxSizeInChars], which is cut into several. */
class SectionWithMaxSizeChunking(
    maxSizeInChars: Int,
    overlapInChars: Int = 0,
) : ChunkMethod {
    private val sections = SectionChunking()
    private val cutter = FixedSizeChunking(maxSizeInChars, overlapInChars)

    override fun chunk(
        documentId: String,
        content: String,
    ): ChunkedDocument =
        ChunkedDocument(
            title = documentTitle(documentId, content),
            chunks =
                sections.split(documentId, content).flatMap { section ->
                    // Chaque morceau garde les titres de sa section
                    cutter.cut(section.content).map { piece -> section.copy(content = piece) }
                },
        )
}
