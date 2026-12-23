package com.demo.rag.happiness.documents

import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.ResponseStatus

@ResponseStatus(HttpStatus.NOT_FOUND)
class UnknownDocumentException(
    id: String,
) : RuntimeException("Unknown document \"$id\"")
