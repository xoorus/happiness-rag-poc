package com.demo.rag.happiness

import com.demo.rag.happiness.controller.DraftController
import com.demo.rag.happiness.generation.AnswerGenerationService
import com.demo.rag.happiness.generation.Draft
import com.demo.rag.happiness.generation.DraftReview
import com.demo.rag.happiness.generation.ReviewStatus
import com.demo.rag.happiness.llm.LlmException
import org.junit.jupiter.api.Test
import org.mockito.Mockito.verifyNoInteractions
import org.mockito.Mockito.`when`
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest
import org.springframework.http.MediaType
import org.springframework.test.context.bean.override.mockito.MockitoBean
import org.springframework.test.web.servlet.MockMvc
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath
import org.springframework.test.web.servlet.result.MockMvcResultMatchers.status

// Contrat HTTP de POST /drafts, sans base ni Ollama
@WebMvcTest(DraftController::class)
class DraftApiTest {
    @Autowired
    lateinit var mockMvc: MockMvc

    @MockitoBean
    lateinit var answerGenerationService: AnswerGenerationService

    @Test
    fun `the profile and the limit have default values`() {
        `when`(
            answerGenerationService.draft("Question", "baseline", 5),
        ).thenReturn(Draft("Objet : test", emptyList(), DraftReview(ReviewStatus.OK, emptyList())))

        postDraft("""{"question": "Question"}""")
            .andExpect(status().isOk)
            .andExpect(jsonPath("$.email").value("Objet : test"))
    }

    @Test
    fun `a blank question is rejected`() {
        postDraft("""{"question": "  "}""").andExpect(status().isBadRequest)

        verifyNoInteractions(answerGenerationService)
    }

    @Test
    fun `an LLM failure is reported as a bad gateway`() {
        `when`(answerGenerationService.draft("Question", "baseline", 5)).thenThrow(LlmException("Ollama injoignable"))

        postDraft("""{"question": "Question"}""")
            .andExpect(status().isBadGateway)
            .andExpect(jsonPath("$.detail").value("Ollama injoignable"))
    }

    private fun postDraft(body: String) = mockMvc.perform(post("/drafts").contentType(MediaType.APPLICATION_JSON).content(body))
}
