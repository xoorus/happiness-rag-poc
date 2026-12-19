package com.demo.rag.happiness.eval

import java.nio.file.Path
import kotlin.io.path.Path

data class EvalOptions(
    val externalBackendUrl: String?,
    val questionsFile: Path,
    /** Held-out set: show the scores without naming the failed questions, so that nothing gets tuned for them. */
    val totalsOnly: Boolean,
    /** Evaluate the generated drafts instead of the search. */
    val drafts: Boolean = false,
) {
    companion object {
        private const val BACKEND_URL_OPTION = "--backend-url="
        private const val QUESTIONS_OPTION = "--questions="
        private const val TOTALS_ONLY_OPTION = "--totals-only"
        private const val DRAFTS_OPTION = "--drafts"
        private val TUNING_SET = Path("data/questions.yaml")

        fun parse(args: Array<String>): EvalOptions {
            var externalBackendUrl: String? = null
            var questionsFile = TUNING_SET
            var totalsOnly = false
            var drafts = false
            for (argument in args) {
                if (argument == TOTALS_ONLY_OPTION) {
                    totalsOnly = true
                    continue
                }
                if (argument == DRAFTS_OPTION) {
                    drafts = true
                    continue
                }
                val value = argument.substringAfter('=', "")
                if (value.isBlank()) throw InvalidOptionException(argument)
                when {
                    argument.startsWith(BACKEND_URL_OPTION) -> externalBackendUrl = value.trimEnd('/')
                    argument.startsWith(QUESTIONS_OPTION) -> questionsFile = Path(value)
                    else -> throw InvalidOptionException(argument)
                }
            }
            return EvalOptions(externalBackendUrl, questionsFile, totalsOnly, drafts)
        }
    }
}
