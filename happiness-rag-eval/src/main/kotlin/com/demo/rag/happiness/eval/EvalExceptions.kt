package com.demo.rag.happiness.eval

/** The command line is wrong: nothing was started. */
class InvalidOptionException(option: String) : RuntimeException(
    "Option invalide : $option (usage : ./gradlew run [--args=\"--backend-url=http://localhost:8080/api\"])"
)

/** Something the evaluation needs is missing (Ollama, a model, the backend): no score can be produced. */
class PrerequisiteException(message: String, cause: Throwable? = null) : RuntimeException(message, cause)
