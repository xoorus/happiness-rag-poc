package com.demo.rag.happiness.eval.search

import java.nio.file.Path
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.io.path.createDirectories
import kotlin.io.path.exists
import kotlin.io.path.getLastModifiedTime
import kotlin.io.path.moveTo
import kotlin.io.path.readLines
import kotlin.io.path.writeText

/** results/actual.md holds the latest run; every earlier run is kept in results/archived/<timestamp>.md. */
class ResultsArchive(
    resultsDir: Path,
) {
    private val actualFile = resultsDir.resolve("actual.md")
    private val archivedDir = resultsDir.resolve("archived")

    /** The "Résultats" block of the current actual.md, or null on the very first run. */
    fun previousSummary(): List<String>? {
        if (!actualFile.exists()) return null
        val lines = actualFile.readLines()
        val titleIndex = lines.indexOf(MarkdownReport.RESULTS_TITLE)
        if (titleIndex < 0) return null
        return lines
            .drop(titleIndex + 1)
            .dropWhile { it != MarkdownReport.FENCE }
            .drop(1)
            .takeWhile { it != MarkdownReport.FENCE }
    }

    /** Archives the current actual.md (named after its last run) and writes the new one. Returns the archived file. */
    fun replaceActual(markdown: String): Path? {
        val archivedFile = archiveActual()
        actualFile.parent.createDirectories()
        actualFile.writeText(markdown)
        return archivedFile
    }

    private fun archiveActual(): Path? {
        if (!actualFile.exists()) return null
        archivedDir.createDirectories()
        val runTime = actualFile.getLastModifiedTime().toInstant().atZone(ZoneId.systemDefault())
        val archivedFile = archivedDir.resolve("${ARCHIVE_NAME_FORMAT.format(runTime)}.md")
        return actualFile.moveTo(archivedFile)
    }

    private companion object {
        val ARCHIVE_NAME_FORMAT: DateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss")
    }
}
