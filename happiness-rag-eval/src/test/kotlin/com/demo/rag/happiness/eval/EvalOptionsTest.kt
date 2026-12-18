package com.demo.rag.happiness.eval

import kotlin.io.path.Path
import kotlin.test.Test
import kotlin.test.assertEquals

class EvalOptionsTest {

    @Test
    fun `the tuning set is used unless another questions file is given`() {
        val defaultOptions = EvalOptions.parse(arrayOf("--backend-url=http://localhost:8080/api/"))
        val testSetOptions = EvalOptions.parse(arrayOf("--questions=data/questions-test.yaml"))

        assertEquals(EvalOptions("http://localhost:8080/api", Path("data/questions.yaml")), defaultOptions)
        assertEquals(EvalOptions(null, Path("data/questions-test.yaml")), testSetOptions)
    }
}
