package com.demo.rag.happiness.llm

import io.micrometer.core.instrument.LongTaskTimer
import io.micrometer.core.instrument.MeterRegistry
import io.micrometer.core.instrument.Tags
import io.micrometer.core.instrument.Timer
import org.springframework.stereotype.Component
import java.time.Duration

/** What one LLM answer cost, whatever the engine. A null value means the engine did not report it. */
data class LlmUsage(
    val load: Duration?,
    val promptEval: Duration?,
    val generation: Duration?,
    val promptTokens: Long?,
    val cachedPromptTokens: Long?,
    val outputTokens: Long?,
    val doneReason: String?,
)

@Component
class LlmMetrics(
    private val registry: MeterRegistry,
) {
    /** Counts the call while it runs: waiting in the engine queue and being processed look the same from here. */
    fun <T> whileActive(
        model: String,
        call: LlmCall,
        block: () -> T,
    ): T {
        val sample =
            LongTaskTimer
                .builder("llm.active")
                .tags(tags(model, call))
                .register(registry)
                .start()
        try {
            return block()
        } finally {
            sample.stop()
        }
    }

    fun record(
        model: String,
        call: LlmCall,
        elapsed: Duration,
        usage: LlmUsage,
    ) {
        val tags = tags(model, call)

        timer("llm.call", tags).record(elapsed)
        usage.load?.let { timer("llm.load", tags).record(it) }
        usage.promptEval?.let { timer("llm.prompt.eval", tags).record(it) }
        usage.generation?.let { timer("llm.generation", tags).record(it) }

        usage.promptTokens?.let { count("llm.tokens", tags.and("kind", "prompt"), it) }
        usage.cachedPromptTokens?.let { count("llm.tokens", tags.and("kind", "prompt_cached"), it) }
        usage.outputTokens?.let { count("llm.tokens", tags.and("kind", "output"), it) }

        // "length" means the answer was cut short
        count("llm.completions", tags.and("done_reason", usage.doneReason ?: "unknown"), 1)
    }

    private fun tags(
        model: String,
        call: LlmCall,
    ) = Tags.of("model", model, "profile", call.profile, "operation", call.operation.label)

    private fun timer(
        name: String,
        tags: Tags,
    ): Timer =
        Timer
            .builder(name)
            .tags(tags)
            .publishPercentileHistogram()
            .minimumExpectedValue(Duration.ofMillis(10))
            .maximumExpectedValue(Duration.ofMinutes(2))
            .register(registry)

    private fun count(
        name: String,
        tags: Tags,
        amount: Long,
    ) = registry.counter(name, tags).increment(amount.toDouble())
}
