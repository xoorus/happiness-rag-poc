package com.demo.rag.happiness.eval

data class EvalOptions(
    val externalBackendUrl: String?,
) {
    companion object {
        private const val BACKEND_URL_OPTION = "--backend-url="

        fun parse(args: Array<String>): EvalOptions {
            var externalBackendUrl: String? = null
            for (argument in args) {
                if (!argument.startsWith(BACKEND_URL_OPTION)) throw InvalidOptionException(argument)
                externalBackendUrl = argument.removePrefix(BACKEND_URL_OPTION).trimEnd('/')
                if (externalBackendUrl.isBlank()) throw InvalidOptionException(argument)
            }
            return EvalOptions(externalBackendUrl)
        }
    }
}
