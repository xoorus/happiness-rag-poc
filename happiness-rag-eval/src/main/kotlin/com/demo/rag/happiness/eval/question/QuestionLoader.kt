package com.demo.rag.happiness.eval.question

import com.demo.rag.happiness.eval.PrerequisiteException
import com.demo.rag.happiness.eval.yamlMapper
import java.nio.file.Path
import kotlin.io.path.exists
import kotlin.io.path.readText
import tools.jackson.databind.ObjectMapper
import tools.jackson.module.kotlin.readValue

class QuestionLoader(private val yamlMapper: ObjectMapper) {

    fun load(questionsFile: Path): List<EvalQuestion> {
        if (!questionsFile.exists()) {
            throw PrerequisiteException("Jeu de questions introuvable : ${questionsFile.toAbsolutePath()}")
        }
        return yamlMapper.readValue(questionsFile.readText())
    }
}
