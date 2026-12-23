package com.demo.rag.happiness.search.rrf

import com.demo.rag.happiness.vectorstore.RetrievedChunk
import org.springframework.stereotype.Component

@Component
class ReciprocalRankFusionImpl : ReciprocalRankFusion {
    override fun merge(
        resultLists: List<List<RetrievedChunk>>,
        limit: Long,
    ): List<FusedChunk> {
        val scores = mutableMapOf<Long, Double>()
        val closestChunks = mutableMapOf<Long, RetrievedChunk>()

        for (results in resultLists) {
            results.forEachIndexed { index, chunk ->
                val rank = index + 1
                scores.merge(chunk.id, 1.0 / (RANK_CONSTANT + rank), Double::plus)
                closestChunks.merge(chunk.id, chunk) { kept, other ->
                    if (other.distance != null &&
                        (kept.distance == null || other.distance < kept.distance)
                    ) {
                        other
                    } else {
                        kept
                    }
                }
            }
        }

        return scores.entries
            .sortedByDescending { it.value }
            .take(limit.toInt())
            .map { FusedChunk(closestChunks.getValue(it.key), it.value) }
    }

    companion object {
        // Value from the original RRF paper (Cormack et al., 2009): flattens the gap between
        // top ranks, so appearing in several lists matters more than being first in one
        private const val RANK_CONSTANT = 60
    }
}
