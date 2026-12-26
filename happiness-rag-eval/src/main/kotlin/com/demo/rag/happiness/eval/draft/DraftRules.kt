package com.demo.rag.happiness.eval.draft

import com.demo.rag.happiness.eval.question.EvalQuestion

/** One yes/no check that code can do on a draft, without judging what the email says. */
enum class DraftRule(
    val label: String,
) {
    FORMAT("format de l'email respecté"),
    PASSAGE_GIVEN("bon passage fourni au LLM"),
    PASSAGE_CITED("bon passage cité"),
    VALID_CITATIONS("citations présentes et valides"),

    /** Approximation: only looks for a word, a draft can say it will check and still invent an answer. */
    ANNOUNCES_CHECK("annonce une vérification"),

    EXPECTED_VALUES("must réussi"),

    /** A failure is a draft to read: the forbidden value can be quoted for a good reason. */
    NO_FORBIDDEN_VALUE("must_not réussi"),
}

object DraftRules {
    private const val SIGNATURE = "Cordialement,\nLe service client Atelier Happiness"
    private val SPACES = Regex("""[\s\u00A0\u202F]+""")
    private val CITATION = Regex("""\[(\d+(?:\s*[,;]\s*\d+)*)]""")

    /** The rules that apply to this question, each passed or not. */
    fun check(
        question: EvalQuestion,
        draft: DraftResult,
    ): Map<DraftRule, Boolean> {
        val email =
            draft.email
                .lines()
                .joinToString("\n") { it.trim() }
                .trim()
        val format =
            DraftRule.FORMAT to
                (email.startsWith("Objet :") && "\nBonjour," in email && email.endsWith(SIGNATURE))

        val values = checkValues(question, email)
        val needs =
            question.needs
                ?: return mapOf(format, DraftRule.ANNOUNCES_CHECK to email.contains("vérifi", ignoreCase = true)) + values

        val cited =
            CITATION
                .findAll(email)
                .flatMap { match -> match.groupValues[1].split(',', ';') }
                .map { it.trim().toInt() }
                .toList()
        val numbers = draft.sources.map { it.number }.toSet()
        return mapOf(
            format,
            DraftRule.PASSAGE_GIVEN to meets(needs, draft.sources),
            DraftRule.PASSAGE_CITED to meets(needs, draft.sources.filter { it.cited }),
            DraftRule.VALID_CITATIONS to (cited.isNotEmpty() && cited.all { it in numbers }),
        ) + values
    }

    /** Only the rules for which the question declares values. */
    private fun checkValues(
        question: EvalQuestion,
        email: String,
    ): Map<DraftRule, Boolean> {
        val text = normalize(email.replace(CITATION, ""))
        return buildMap {
            if (question.must.isNotEmpty()) {
                put(DraftRule.EXPECTED_VALUES, question.must.all { contains(text, it) })
            }
            if (question.mustNot.isNotEmpty()) {
                put(DraftRule.NO_FORBIDDEN_VALUE, question.mustNot.none { contains(text, it) })
            }
        }
    }

    // Markdown, typographic spaces and apostrophes must not hide a value
    private fun normalize(text: String): String =
        text
            .lowercase()
            .replace("*", "")
            .replace('’', '\'')
            .replace(SPACES, " ")

    // Whole values only: "3 mois" is not found in "13 mois"
    private fun contains(
        text: String,
        spellings: String,
    ): Boolean =
        spellings.split('|').any {
            val value = Regex.escape(normalize(it.trim()))
            Regex("""(?<![\p{L}\d])(?<!\d[,.])$value(?![\p{L}\d])""").containsMatchIn(text)
        }

    private fun meets(
        needs: List<List<String>>,
        sources: List<DraftResult.Source>,
    ): Boolean {
        val keys = sources.map { it.key }.toSet()
        return needs.all { alternatives -> alternatives.any { it in keys } }
    }
}
