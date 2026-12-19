package com.demo.rag.happiness.eval.question

import com.demo.rag.happiness.eval.yamlMapper
import java.nio.file.Path
import kotlin.io.path.writeText
import kotlin.test.Test
import kotlin.test.assertEquals
import org.junit.jupiter.api.io.TempDir

class QuestionLoaderTest {

    @TempDir
    private lateinit var directory: Path

    @Test
    fun `needs are read from one key, several keys, passages needed together or no answer`() {
        val questionsFile = directory.resolve("questions.yaml")
        questionsFile.writeText(
            """
            - id: q01
              question: "Une seule clé"
              expected: "cgv > Article 5 – Paiement"
            - id: q02
              question: "Plusieurs clés"
              expected:
                - "cgv > Article 6 – Livraison"
                - "faq > Où livrez-vous ?"
            - id: q03
              question: "Sans réponse"
              expected: null
            - id: q04
              question: "Plusieurs passages nécessaires"
              expected_all:
                - "pro > Vitesse"
                - ["pro > Couple", "dépannage > Couple"]
            """.trimIndent(),
        )

        val questions = QuestionLoader(yamlMapper()).load(questionsFile)

        assertEquals(
            listOf(
                listOf(listOf("cgv > Article 5 – Paiement")),
                listOf(listOf("cgv > Article 6 – Livraison", "faq > Où livrez-vous ?")),
                null,
                listOf(listOf("pro > Vitesse"), listOf("pro > Couple", "dépannage > Couple")),
            ),
            questions.map { it.needs },
        )
    }
}
