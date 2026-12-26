package com.demo.rag.happiness.eval

import kotlin.io.path.Path
import kotlin.test.Test
import kotlin.test.assertEquals

class EvalOptionsTest {
    @Test
    fun `the tuning set is reported in full unless other options are given`() {
        val defaultOptions = EvalOptions.parse(arrayOf("--backend-url=http://localhost:8080/api/"))
        val testSetOptions = EvalOptions.parse(arrayOf("--questions=data/questions-test.yaml", "--totals-only"))

        assertEquals(EvalOptions("http://localhost:8080/api", Path("data/questions.yaml"), totalsOnly = false), defaultOptions)
        assertEquals(EvalOptions(null, Path("data/questions-test.yaml"), totalsOnly = true), testSetOptions)
    }

    @Test
    fun `the evaluation can be limited to some search profiles`() {
        val options = EvalOptions.parse(arrayOf("--profiles=baseline, multiquery-rrf"))

        assertEquals(listOf("baseline", "multiquery-rrf"), options.profiles)
    }
}
