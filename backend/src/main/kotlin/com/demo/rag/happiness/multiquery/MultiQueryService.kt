package com.demo.rag.happiness.multiquery

import com.demo.rag.happiness.llm.LlmClient
import com.demo.rag.happiness.retrieval.RetrievalService
import com.demo.rag.happiness.retrieval.RetrievedChunk
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class MultiQueryService(
    private val retrievalService: RetrievalService,
    private val llmClient: LlmClient
) {

    private val log = LoggerFactory.getLogger(javaClass)

    private val prompt = "Tu reformules des questions de clients pour une recherche dans des CGV ou dans une fiche produit.\n" +
            "Je souhaite que tu reformules la question du client. Utilise des termes simples." +
            "Explicite si l'objet est défectueux ou fonctionnel." +
            "Ne réponds pas à la question.\n" +
            "Renvoie uniquement la question reformulée.\n"

    fun search(question: String, limit: Long): List<RetrievedChunk> {
        log.info("Multiquery searching for $question")
        val rawQuestionResults = retrievalService.search(question, limit)
        log.info("raw results : $rawQuestionResults")

        val reffinedQuestion = rewriteQuestion(question)
        log.info("reffinedQuestion : $reffinedQuestion")

        val reffinedQuestionResults = retrievalService.search(reffinedQuestion, limit)
        log.info("reffinedQuestion results : $reffinedQuestionResults")

        // TODO("inject ReciprocalRankFusion + fuse()")
        return listOf()
    }

    private fun rewriteQuestion(question: String) : String {
        return llmClient.prompt(prompt, question)
    }

}