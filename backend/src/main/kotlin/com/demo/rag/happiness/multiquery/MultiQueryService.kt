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

    private val prompt = """
    Tu prépares la question d'un client pour une recherche dans la documentation d'un site e-commerce : les conditions générales de vente (CGV) et les fiches produits.

    Réécris la question avec le vocabulaire de ces documents. Nomme la situation du client par le terme qu'emploierait un service client ou un juriste, par exemple : produit défectueux, panne, droit de rétractation, remboursement, retour, échange de taille, garantie commerciale, garantie légale, frais de livraison, moyens de paiement, utilisation du produit.
    Si deux de ces termes peuvent s'appliquer, cite les deux plutôt que d'en choisir un. Jamais plus de deux.

    Règles :
    - Garde tous les faits de la question : le nom du produit, les durées, les dates, les montants, les tailles.
    - N'ajoute aucun fait absent de la question. N'écris jamais ce que la situation n'est pas.
    - Ne réponds pas à la question.
    - Écris une vraie question en une phrase, pas une liste de mots-clés. Renvoie-la seule, sans guillemets ni explication.
    """.trimIndent()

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