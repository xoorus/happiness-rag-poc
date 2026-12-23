package com.demo.rag.happiness.search

import org.springframework.stereotype.Service

@Service
class SearchProfileService(
    pipelines: List<SearchPipeline>,
) {
    private val pipelinesByProfile = pipelines.associateBy { it.profile }.toSortedMap()

    fun profiles(): List<String> = pipelinesByProfile.keys.toList()

    fun search(
        profile: String,
        question: String,
        limit: Long,
    ): List<SearchHit> {
        val pipeline = pipelinesByProfile[profile] ?: throw UnknownSearchProfileException(profile, profiles())
        return pipeline.search(question, limit)
    }
}
