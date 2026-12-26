package com.demo.rag.happiness.search.pipelines

import com.demo.rag.happiness.llm.LlmCall
import com.demo.rag.happiness.llm.LlmClient
import com.demo.rag.happiness.llm.LlmOperation
import com.demo.rag.happiness.search.SearchHit
import com.demo.rag.happiness.search.SearchPipeline
import com.demo.rag.happiness.search.retrieval.VectorRetrievalService
import com.demo.rag.happiness.search.rrf.ReciprocalRankFusion
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class MultiQueryPipeline(
    private val vectorRetrievalService: VectorRetrievalService,
    private val llmClient: LlmClient,
    private val reciprocalRankFusion: ReciprocalRankFusion,
) : SearchPipeline {
    override val profile = "multiquery-rrf"

    private val log = LoggerFactory.getLogger(javaClass)

    private val prompt =
        """
        Tu prépares la question d'un client pour une recherche dans la documentation d'un site e-commerce : les conditions générales de vente (CGV) et les fiches produits.

        Réécris la question avec le vocabulaire de ces documents. Nomme la situation du client par le terme qu'emploierait un service client ou un juriste, par exemple : produit défectueux, panne, droit de rétractation, remboursement, retour, échange de taille, garantie commerciale, garantie légale, frais de livraison, moyens de paiement, utilisation du produit.
        Si deux de ces termes peuvent s'appliquer, cite les deux plutôt que d'en choisir un. Jamais plus de deux.

        Règles :
        - Garde tous les faits de la question : le nom du produit, les durées, les dates, les montants, les tailles.
        - N'ajoute aucun fait absent de la question. N'écris jamais ce que la situation n'est pas.
        - Ne réponds pas à la question.
        - Écris une vraie question en une phrase, pas une liste de mots-clés. Renvoie-la seule, sans guillemets ni explication.
        """.trimIndent()

    override fun search(
        question: String,
        limit: Long,
    ): List<SearchHit> {
        val rawQuestionResults = vectorRetrievalService.search(question, CANDIDATES_PER_QUERY)

        val refinedQuestion = rewriteQuestion(question)
        log.info("Refined question: {}", refinedQuestion)
        val refinedQuestionResults = vectorRetrievalService.search(refinedQuestion, CANDIDATES_PER_QUERY)

        val fused = reciprocalRankFusion.merge(listOf(rawQuestionResults, refinedQuestionResults), limit)
        log.debug("Fused results: {}", fused.map { "%.4f %s".format(it.score, it.chunk.documentId) })
        return fused.map { SearchHit(it.chunk, it.score) }
    }

    private fun rewriteQuestion(question: String): String = llmClient.prompt(prompt, question, LlmCall(profile, LlmOperation.REWRITE))

    companion object {
        // Wider than the final limit: a passage ranked 9th by one query must reach the fusion
        // to be lifted by the other one. 20 is also the backend's own maximum for `limit`.
        private const val CANDIDATES_PER_QUERY = 20L
    }
}
