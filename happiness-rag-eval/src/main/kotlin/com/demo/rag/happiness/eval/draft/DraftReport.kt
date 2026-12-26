package com.demo.rag.happiness.eval.draft

import com.demo.rag.happiness.eval.question.EvalQuestion
import kotlin.time.Duration
import kotlin.time.DurationUnit

data class ScoredDraft(
    val question: EvalQuestion,
    val draft: DraftResult,
    val checks: Map<DraftRule, Boolean>,
    val latency: Duration,
)

object DraftReport {
    /** For each rule, how many drafts pass it among those it applies to. */
    fun totals(drafts: List<ScoredDraft>): List<String> {
        val rules =
            DraftRule.entries.mapNotNull { rule ->
                val results = drafts.mapNotNull { it.checks[rule] }
                if (results.isEmpty()) null else rule.label.padEnd(34) + "${results.count { it }}/${results.size}"
            }
        val median = drafts.map { it.latency }.sorted()[drafts.size / 2]
        val toReview = "NEED_HUMAN_REVIEW".padEnd(34) + "${drafts.count { it.draft.review.needsHuman }}/${drafts.size}"
        return listOf("══════════ Brouillons ══════════") + rules + toReview +
            "latence médiane".padEnd(34) + "%.1f s".format(median.toDouble(DurationUnit.SECONDS))
    }

    /** The whole email with its expected facts, to be read and ticked by hand. */
    fun details(scored: ScoredDraft): String =
        buildString {
            val question = scored.question
            appendLine("### ${question.id}")
            appendLine()
            appendLine("**Question** : ${question.question}")
            appendLine()
            scored.checks.forEach { (rule, passed) -> appendLine("- ${if (passed) "✅" else "❌"} ${rule.label}") }
            val review = scored.draft.review
            if (review.needsHuman) appendLine("- ⚠️ NEED_HUMAN_REVIEW")
            review.warnings.forEach { appendLine("    - ${it.type} : ${it.value}") }
            appendLine()
            appendLine("```")
            appendLine(scored.draft.email)
            appendLine("```")
            appendLine()
            appendLine("<details><summary>Passages fournis au LLM</summary>")
            appendLine()
            scored.draft.sources.forEach {
                appendLine("**[${it.number}] ${it.key}**")
                appendLine()
                appendLine(it.content)
                appendLine()
            }
            appendLine("</details>")
            if (question.facts.isNotEmpty() || question.trap != null) {
                appendLine()
                appendLine("À cocher à la main :")
                question.facts.forEach { appendLine("- [ ] $it") }
                question.trap?.let { appendLine("- [ ] piège évité : $it") }
            }
        }
}
