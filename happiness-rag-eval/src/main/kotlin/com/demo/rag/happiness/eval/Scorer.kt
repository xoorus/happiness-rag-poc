package com.demo.rag.happiness.eval

/** Where the expected passage landed for one question. */
sealed interface QuestionOutcome {
    /** Found among the fetched results, at this rank (1 = first). */
    data class Found(val rank: Int) : QuestionOutcome

    /** Not among the fetched results at all: a poor search, or an `expected` key that matches no passage. */
    data object NotFound : QuestionOutcome

    /** `expected: null`: the documents hold no answer, so the question is excluded from recall. */
    data object NoExpectedAnswer : QuestionOutcome
}

data class Recall(val k: Int, val hits: Int, val total: Int)

object Scorer {

    fun outcomeOf(expectedKey: String?, resultKeys: List<String>): QuestionOutcome {
        if (expectedKey == null) return QuestionOutcome.NoExpectedAnswer
        val index = resultKeys.indexOf(expectedKey)
        return if (index < 0) QuestionOutcome.NotFound else QuestionOutcome.Found(index + 1)
    }

    fun recallAt(k: Int, outcomes: List<QuestionOutcome>): Recall {
        val scoredOutcomes = outcomes.filterNot { it == QuestionOutcome.NoExpectedAnswer }
        val hits = scoredOutcomes.count { it is QuestionOutcome.Found && it.rank <= k }
        return Recall(k, hits, scoredOutcomes.size)
    }
}
