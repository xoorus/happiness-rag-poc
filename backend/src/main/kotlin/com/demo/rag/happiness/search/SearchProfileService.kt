package com.demo.rag.happiness.search

import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.Timer
import org.springframework.stereotype.Service
import java.util.function.Supplier

@Service
class SearchProfileService(
    pipelines: List<SearchPipeline>,
    private val meterRegistry: MeterRegistry,
) {
    private val pipelinesByProfile = pipelines.associateBy { it.profile }.toSortedMap()

    fun profiles(): List<String> = pipelinesByProfile.keys.toList()

    fun search(
        profile: String,
        question: String,
        limit: Long,
    ): List<SearchHit> {
        val pipeline = pipelinesByProfile[profile] ?: throw UnknownSearchProfileException(profile, profiles())
        // For multiquery-rrf, this includes the rewrite call to the LLM
        val timer =
            Timer
                .builder("rag.search")
                .tag("profile", profile)
                .publishPercentileHistogram()
                .register(meterRegistry)
        return timer.record(Supplier { pipeline.search(question, limit) })!!
    }
}
