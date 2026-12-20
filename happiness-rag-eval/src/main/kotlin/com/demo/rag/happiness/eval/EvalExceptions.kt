package com.demo.rag.happiness.eval

/** The command line is wrong: nothing was started. */
class InvalidOptionException(
    option: String,
) : RuntimeException(
        "Option invalide : $option (usage : ./gradlew run [--args=\"--backend-url=http://localhost:8080/api --questions=data/questions-test.yaml --totals-only --drafts\"])",
    )

/** Something the evaluation needs is missing (Ollama, a model, the questions file): no score can be produced. */
class PrerequisiteException(
    message: String,
    cause: Throwable? = null,
) : RuntimeException(message, cause)

/** The backend failed during the evaluation (unreachable, error status): the score would be meaningless. */
class BackendCallException(
    message: String,
    cause: Throwable? = null,
) : RuntimeException(message, cause)
