package com.demo.rag.happiness.eval.search

import java.nio.file.Path
import java.nio.file.attribute.FileTime
import java.time.LocalDateTime
import java.time.ZoneId
import kotlin.io.path.createDirectories
import kotlin.io.path.listDirectoryEntries
import kotlin.io.path.readText
import kotlin.io.path.setLastModifiedTime
import kotlin.io.path.writeText
import kotlin.test.Test
import kotlin.test.assertEquals
import org.junit.jupiter.api.io.TempDir

class ResultsArchiveTest {

    @TempDir
    lateinit var resultsDir: Path

    @Test
    fun `replacing the report archives the previous one under the time it was produced`() {
        val previousRun = LocalDateTime.of(2026, 12, 15, 18, 55, 17).atZone(ZoneId.systemDefault()).toInstant()
        val actualFile = resultsDir.resolve("actual.md")
        actualFile.writeText("ancien rapport")
        actualFile.setLastModifiedTime(FileTime.from(previousRun))

        ResultsArchive(resultsDir).replaceActual("nouveau rapport")

        val archivedFiles = resultsDir.resolve("archived").listDirectoryEntries()
        assertEquals(listOf("2026-12-15_18-55-17.md"), archivedFiles.map { it.fileName.toString() })
        assertEquals("ancien rapport", archivedFiles.single().readText())
        assertEquals("nouveau rapport", actualFile.readText())
    }

    @Test
    fun `previous summary is the results block of the current report`() {
        resultsDir.createDirectories()
        resultsDir.resolve("actual.md").writeText(
            """
            - Commit : first live eval + scores (5401147)

            ## Précédents résultats
            ```
            Aucun (premier run)
            ```

            ## Résultats
            ```
            ══════════ Résultats ══════════
            Recall@5 = 5/8 (62 %)
            Ratées (hors top 5) : q01, q03, q05
            ```

            ## Détails
            ```
            q01 ❌ rang 7 (hors top 5)
            ```
            """.trimIndent()
        )

        val previousSummary = ResultsArchive(resultsDir).previousSummary()

        assertEquals(
            listOf(
                "══════════ Résultats ══════════",
                "Recall@5 = 5/8 (62 %)",
                "Ratées (hors top 5) : q01, q03, q05",
            ),
            previousSummary,
        )
    }
}
