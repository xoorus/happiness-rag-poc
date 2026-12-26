package com.demo.rag.happiness.generation

import com.demo.rag.happiness.documents.DocumentCatalog
import com.demo.rag.happiness.llm.LlmCall
import com.demo.rag.happiness.llm.LlmClient
import com.demo.rag.happiness.llm.LlmOperation
import com.demo.rag.happiness.search.SearchProfileService
import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.Tags
import io.micrometer.core.instrument.Timer
import org.springframework.stereotype.Service

@Service
class AnswerGenerationService(
    private val searchProfileService: SearchProfileService,
    private val documentCatalog: DocumentCatalog,
    private val promptBuilder: PromptBuilder,
    private val llmClient: LlmClient,
    private val draftValidator: DraftValidator,
    private val meterRegistry: MeterRegistry,
) {
    fun draft(
        question: String,
        profile: String,
        limit: Long,
    ): Draft {
        val sample = Timer.start(meterRegistry)
        val chunks = searchProfileService.search(profile, question, limit).map { it.chunk }
        if (chunks.isEmpty()) {
            throw EmptyIndexException()
        }

        val titles = documentCatalog.list().associate { it.id to it.title }
        val passages = chunks.map { Passage(titles[it.documentId] ?: it.documentId, it.headings, it.content) }
        val email =
            llmClient.prompt(
                promptBuilder.systemPrompt,
                promptBuilder.userMessage(question, passages),
                LlmCall(profile, LlmOperation.DRAFT),
            )

        val cited = citedNumbers(email)
        val sources =
            chunks.zip(passages).mapIndexed { index, (chunk, passage) ->
                val number = index + 1
                DraftSource(number, chunk.documentId, passage.documentTitle, passage.headings, passage.content, number in cited)
            }
        val review = draftValidator.review(email, question, passages)
        count(profile, review)
        sample.stop(
            Timer
                .builder("rag.draft")
                .tag("profile", profile)
                .publishPercentileHistogram()
                .register(meterRegistry),
        )
        return Draft(email, sources, review)
    }

    private fun count(
        profile: String,
        review: DraftReview,
    ) {
        val tags = Tags.of("model", llmClient.model, "profile", profile)
        meterRegistry.counter("rag.draft.review", tags.and("status", review.status.name)).increment()
        review.warnings.forEach { meterRegistry.counter("rag.draft.warnings", tags.and("type", it.type.name)).increment() }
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
