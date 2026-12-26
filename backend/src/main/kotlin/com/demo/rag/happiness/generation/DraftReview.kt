package com.demo.rag.happiness.generation

enum class ReviewStatus {
    OK,
    NEED_HUMAN_REVIEW,
}

enum class DraftWarningType {
    /** A number that is neither in the retrieved passages nor in the customer's message. */
    UNSOURCED_NUMBER,

    /** A number that was retrieved, but not in the passages its sentence cites. */
    NOT_IN_CITED_PASSAGE,

    /** A number with a unit, taken from a passage, in a sentence that cites nothing. */
    NUMBER_WITHOUT_CITATION,

    /** A citation of a passage that was never given to the LLM. */
    UNKNOWN_CITATION,
}

data class DraftWarning(
    val type: DraftWarningType,
    val value: String,
)

/** What code can tell about a draft. OK does not mean the draft is right, only that no number looks made up. */
data class DraftReview(
    val status: ReviewStatus,
    val warnings: List<DraftWarning>,
)
