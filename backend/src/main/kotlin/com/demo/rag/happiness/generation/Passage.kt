package com.demo.rag.happiness.generation

data class Passage(
    val documentTitle: String,
    val headings: List<String>,
    val content: String,
)
