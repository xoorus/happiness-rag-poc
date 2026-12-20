package com.demo.rag.happiness.eval.search

/** Where the expected passage landed for one question. */
sealed interface QuestionOutcome {
    /** Found among the fetched results, at this rank (1 = first). */
    data class Found(
        val rank: Int,
    ) : QuestionOutcome

    /** Not among the fetched results at all: a poor search, or `expected` keys that match no passage. */
    data object NotFound : QuestionOutcome

    /** `expected: null`: the documents hold no answer, so the question is excluded from recall. */
    data object NoExpectedAnswer : QuestionOutcome
}

data class Recall(
    val k: Int,
    val hits: Int,
    val total: Int,
)

object Scorer {
    /** The rank at which every need is met: one passage per need is enough, whichever comes first. */
    fun outcomeOf(
        needs: List<List<String>>?,
        resultKeys: List<String>,
    ): QuestionOutcome {
        if (needs == null) return QuestionOutcome.NoExpectedAnswer
        val indexes = needs.map { alternatives -> resultKeys.indexOfFirst { it in alternatives } }
        return if (indexes.any { it < 0 }) QuestionOutcome.NotFound else QuestionOutcome.Found(indexes.max() + 1)
    }

    fun recallAt(
        k: Int,
        outcomes: List<QuestionOutcome>,
    ): Recall {
        val scoredOutcomes = outcomes.filterNot { it == QuestionOutcome.NoExpectedAnswer }
        val hits = scoredOutcomes.count { it is QuestionOutcome.Found && it.rank <= k }
        return Recall(k, hits, scoredOutcomes.size)
    }

    /** Average of 1/rank: unlike recall, it also sees progress inside the top k. */
    fun meanReciprocalRank(outcomes: List<QuestionOutcome>): Double {
        val scoredOutcomes = outcomes.filterNot { it == QuestionOutcome.NoExpectedAnswer }
        if (scoredOutcomes.isEmpty()) return 0.0
        return scoredOutcomes.map { if (it is QuestionOutcome.Found) 1.0 / it.rank else 0.0 }.average()
    }
}
