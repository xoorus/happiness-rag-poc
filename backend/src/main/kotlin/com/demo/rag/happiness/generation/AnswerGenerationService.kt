package com.demo.rag.happiness.generation

import com.demo.rag.happiness.documents.DocumentCatalog
import com.demo.rag.happiness.llm.LlmClient
import com.demo.rag.happiness.search.SearchProfileService
import org.springframework.stereotype.Service

@Service
class AnswerGenerationService(
    private val searchProfileService: SearchProfileService,
    private val documentCatalog: DocumentCatalog,
    private val promptBuilder: PromptBuilder,
    private val llmClient: LlmClient,
) {
    fun draft(
        question: String,
        profile: String,
        limit: Long,
    ): Draft {
        val chunks = searchProfileService.search(profile, question, limit).map { it.chunk }
        if (chunks.isEmpty()) {
            throw EmptyIndexException()
        }

        val titles = documentCatalog.list().associate { it.id to it.title }
        val passages = chunks.map { Passage(titles[it.documentId] ?: it.documentId, it.headings, it.content) }
        val email = llmClient.prompt(promptBuilder.systemPrompt, promptBuilder.userMessage(question, passages))

        val cited = citedNumbers(email)
        val sources =
            chunks.zip(passages).mapIndexed { index, (chunk, passage) ->
                val number = index + 1
                DraftSource(number, chunk.documentId, passage.documentTitle, passage.headings, passage.content, number in cited)
            }
        return Draft(email, sources)
    }

    private fun citedNumbers(email: String): Set<Int> =
        CITATION
            .findAll(email)
            .flatMap { match -> match.groupValues[1].split(',', ';') }
            .mapNotNull { it.trim().toIntOrNull() }
            .toSet()

    private companion object {
        val CITATION = Regex("""\[(\d+(?:\s*[,;]\s*\d+)*)]""")
    }
}
