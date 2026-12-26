package com.demo.rag.happiness.generation

import org.springframework.stereotype.Component

/**
 * Checks the numbers and citations of a draft against what the search returned, without another LLM call.
 * It cannot see a rule that is correctly quoted but wrongly applied.
 */
@Component
class DraftValidator {
    fun review(
        email: String,
        question: String,
        passages: List<Passage>,
    ): DraftReview {
        val perPassage = passages.map { numbers(passageText(it)) }
        val asked = numbers(question)
        val retrieved = perPassage.flatten() + asked

        val warnings =
            sentences(email).flatMap { sentence ->
                val cited = citations(sentence)
                val unknown =
                    cited
                        .filter { it !in 1..passages.size }
                        .map { DraftWarning(DraftWarningType.UNKNOWN_CITATION, "[$it]") }
                val citedNumbers = cited.mapNotNull { perPassage.getOrNull(it - 1) }.flatten()

                unknown +
                    numbers(sentence).mapNotNull { number ->
                        val type =
                            when {
                                !number.isIn(retrieved) -> DraftWarningType.UNSOURCED_NUMBER
                                number.isIn(asked) -> null
                                cited.isNotEmpty() && !number.isIn(citedNumbers) -> DraftWarningType.NOT_IN_CITED_PASSAGE
                                cited.isEmpty() && number.unit != null -> DraftWarningType.NUMBER_WITHOUT_CITATION
                                else -> null
                            }
                        type?.let { DraftWarning(it, number.toString()) }
                    }
            }

        val needsReview = warnings.any { it.type == DraftWarningType.UNSOURCED_NUMBER }
        return DraftReview(if (needsReview) ReviewStatus.NEED_HUMAN_REVIEW else ReviewStatus.OK, warnings.distinct())
    }

    private data class Number(
        val value: String,
        val unit: String?,
    ) {
        /** A number with a unit must be found with that unit: "10 jours" is not backed by "Article 10". */
        fun isIn(others: List<Number>): Boolean = others.any { it.value == value && (unit == null || it.unit == unit) }

        override fun toString() = if (unit == null) value else "$value $unit"
    }

    private fun passageText(passage: Passage): String =
        (listOf(passage.documentTitle) + passage.headings + passage.content).joinToString("\n")

    private fun sentences(email: String): List<String> = email.replace(LIST_MARKER, "").split(SENTENCE_END).filter { it.isNotBlank() }

    private fun citations(sentence: String): List<Int> =
        CITATION
            .findAll(sentence)
            .flatMap { match -> match.groupValues[1].split(',', ';') }
            .mapNotNull { it.trim().toIntOrNull() }
            .toList()

    private fun numbers(text: String): List<Number> {
        val cleaned =
            text
                .replace(CITATION, " ")
                .replace(LIST_MARKER, " ")
                .replace(THOUSANDS_SEPARATOR, "")
        val digits = DIGITS.findAll(cleaned).map { number(it.groupValues[1], it.groupValues[2]) }
        // Spelled numbers only count with a unit: "six semaines" is a delay, "une question" is not
        val words = SPELLED.findAll(cleaned).map { number(WORDS.getValue(it.groupValues[1].lowercase()), it.groupValues[2]) }
        return (digits + words).toList()
    }

    private fun number(
        value: String,
        unit: String,
    ): Number {
        val normalizedValue = value.replace(',', '.').toBigDecimal().stripTrailingZeros()
        return Number(normalizedValue.toPlainString(), unit.takeIf { it.isNotBlank() }?.let(::normalizedUnit))
    }

    private fun normalizedUnit(unit: String): String {
        val lower = unit.lowercase()
        return when {
            lower == "€" || lower.startsWith("euro") -> "€"
            lower == "%" -> "%"
            lower.startsWith("jour") -> if ("ouvr" in lower) "jours ouvrés" else "jours"
            lower.startsWith("semaine") -> "semaines"
            lower == "mois" -> "mois"
            lower.startsWith("an") -> "ans"
            lower.startsWith("heure") -> "heures"
            else -> "minutes"
        }
    }

    private companion object {
        val CITATION = Regex("""\[(\d+(?:\s*[,;]\s*\d+)*)]""")

        // A citation written after the full stop stays with its sentence
        val SENTENCE_END = Regex("""\n+|(?<=[.!?])\s+(?!\[)""")
        val LIST_MARKER = Regex("""(?m)^\s*\d+[.)]\s""")
        val THOUSANDS_SEPARATOR = Regex("""(?<=\d)[ \u00A0\u202F](?=\d{3}(?!\d))""")

        const val UNIT =
            """(€|%|euros?\b|jours?(?:\s+ouvr[ée]s?)?|semaines?\b|mois\b|ans?\b|années?\b|heures?\b|minutes?\b)"""
        val DIGITS = Regex("""(\d+(?:[.,]\d+)?)(?:\s*$UNIT)?""", RegexOption.IGNORE_CASE)

        val WORDS =
            mapOf(
                "un" to "1",
                "une" to "1",
                "deux" to "2",
                "trois" to "3",
                "quatre" to "4",
                "cinq" to "5",
                "six" to "6",
                "sept" to "7",
                "huit" to "8",
                "neuf" to "9",
                "dix" to "10",
                "douze" to "12",
                "quatorze" to "14",
                "quinze" to "15",
                "trente" to "30",
            )
        val SPELLED = Regex("""(?<![\p{L}-])(${WORDS.keys.joinToString("|")})\s+$UNIT""", RegexOption.IGNORE_CASE)
    }
}
