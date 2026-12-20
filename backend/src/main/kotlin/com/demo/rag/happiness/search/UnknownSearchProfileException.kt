package com.demo.rag.happiness.search

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.BAD_REQUEST)
class UnknownSearchProfileException(
    profile: String,
    available: List<String>,
) : RuntimeException("Unknown search profile \"$profile\" (available: ${available.joinToString()})")
