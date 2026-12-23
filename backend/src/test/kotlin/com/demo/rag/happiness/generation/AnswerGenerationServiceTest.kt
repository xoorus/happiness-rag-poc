package com.demo.rag.happiness.generation

import com.demo.rag.happiness.documents.DocumentCatalog
import com.demo.rag.happiness.ingestion.SectionChunking
import com.demo.rag.happiness.llm.LlmCall
import com.demo.rag.happiness.llm.LlmClient
import com.demo.rag.happiness.search.SearchHit
import com.demo.rag.happiness.search.SearchPipeline
import com.demo.rag.happiness.search.SearchProfileService
import com.demo.rag.happiness.vectorstore.RetrievedChunk
import io.micrometer.core.instrument.simple.SimpleMeterRegistry
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import java.nio.file.Path
import kotlin.io.path.writeText
import kotlin.test.assertContains
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith

class AnswerGenerationServiceTest {
    @TempDir
    lateinit var directory: Path

    private var llmCalls = 0
    private var userMessage = ""

    @Test
    fun `draft returns the email and marks the cited passages`() {
        directory.resolve("cgv.md").writeText("# Conditions générales\n\nTexte.")
        val service = service(answer = "Six semaines [1, 3]. Frais à votre charge [1][9].", chunks = (1L..3L).map(::chunk))

        val draft = service.draft("Puis-je renvoyer ?", "baseline", 5)

        assertEquals("Six semaines [1, 3]. Frais à votre charge [1][9].", draft.email)
        assertEquals(listOf(1, 2, 3), draft.sources.map { it.number })
        assertEquals(listOf(true, false, true), draft.sources.map { it.cited })
        assertEquals("Conditions générales", draft.sources.first().documentTitle)
        assertContains(userMessage, "[2] Conditions générales > Section 2\nContenu 2")
    }

    @Test
    fun `draft does not call the LLM when nothing is indexed`() {
        val service = service(answer = "inutile", chunks = emptyList())

        assertFailsWith<EmptyIndexException> { service.draft("Question", "baseline", 5) }

        assertEquals(0, llmCalls)
    }

    private fun chunk(id: Long) = RetrievedChunk(id, "cgv", listOf("Section $id"), "Contenu $id", 0.5)

    private fun service(
        answer: String,
        chunks: List<RetrievedChunk>,
    ): AnswerGenerationService {
        val pipeline =
            object : SearchPipeline {
                override val profile = "baseline"

                override fun search(
                    question: String,
                    limit: Long,
                ) = chunks.map { SearchHit(it, score = null) }
            }
        val llm =
            object : LlmClient {
                override fun prompt(
                    systemPrompt: String,
                    userMessage: String,
                    call: LlmCall,
                ): String {
                    llmCalls++
                    this@AnswerGenerationServiceTest.userMessage = userMessage
                    return answer
                }
            }
        val catalog = DocumentCatalog(directory.toString(), SectionChunking())
        val registry = SimpleMeterRegistry()
        val search = SearchProfileService(listOf(pipeline), registry)
        return AnswerGenerationService(search, catalog, PromptBuilder(), llm, registry)
    }
}
