package com.demo.rag.happiness.eval.report

import com.demo.rag.happiness.eval.PrerequisiteException
import java.nio.file.Path
import java.util.concurrent.TimeUnit

/** The backend code a score belongs to: without it, two reports cannot be compared. */
data class CommitInfo(
    val hash: String,
    val subject: String,
    val date: String,
    val hasUncommittedBackendChanges: Boolean,
)

class GitCommitReader(
    private val repositoryDir: Path,
) {
    fun read(): CommitInfo {
        val (hash, subject, date) =
            git("log", "-1", "--format=%h%n%s%n%cd", "--date=format:%Y-%m-%d %H:%M:%S")
                .lines()
        val backendStatus = git("status", "--porcelain", "--", "backend")
        return CommitInfo(hash, subject, date, hasUncommittedBackendChanges = backendStatus.isNotBlank())
    }

    private fun git(vararg arguments: String): String {
        val process =
            ProcessBuilder("git", *arguments)
                .directory(repositoryDir.toFile())
                .redirectErrorStream(true)
                .start()
        val output = process.inputStream.bufferedReader().readText()
        if (!process.waitFor(10, TimeUnit.SECONDS) || process.exitValue() != 0) {
            throw PrerequisiteException("git ${arguments.first()} a échoué dans ${repositoryDir.toAbsolutePath()} : $output")
        }
        return output.trim()
    }
}

data class RunHeader(
    val commit: CommitInfo,
    val embeddingModel: String,
    val questionsFileName: String,
)
