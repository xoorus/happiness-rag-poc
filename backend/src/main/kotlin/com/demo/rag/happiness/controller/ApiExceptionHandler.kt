package com.demo.rag.happiness.controller

import com.demo.rag.happiness.embedding.EmbeddingException
import com.demo.rag.happiness.generation.EmptyIndexException
import com.demo.rag.happiness.llm.LlmException
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class ApiExceptionHandler {

    private val log = LoggerFactory.getLogger(javaClass)

    @ExceptionHandler(LlmException::class, EmbeddingException::class)
    fun modelFailure(exception: RuntimeException): ProblemDetail {
        log.error("Model call failed", exception)
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_GATEWAY, exception.message ?: "Model call failed")
    }

    @ExceptionHandler(EmptyIndexException::class)
    fun emptyIndex(exception: EmptyIndexException): ProblemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE, exception.message!!)
}
