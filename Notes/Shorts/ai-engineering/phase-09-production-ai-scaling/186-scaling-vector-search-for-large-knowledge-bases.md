# Scaling Vector Search for Large Knowledge Bases

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#186)
- **Why it matters:** Brute-force search over millions of vectors is too slow; large knowledge bases need indexes and smart filtering.

## Overview
Exact search compares the query to every vector. Fine for thousands, slow for tens of millions. Approximate indexes trade a little accuracy for large speedups, like a map to the right shelves instead of checking every book.

## Diagram
```text
 query --> embed --> ANN index (HNSW) + access filter
                         | top ~100 candidates
                         v
                     reranker (slower, precise)
                         | top 5
                         v
                        LLM
```
*A fast approximate index narrows candidates. A reranker picks the best few.*

## How It Works
- **ANN indexes** (HNSW graphs, IVF clusters) find approximate nearest neighbors without a full scan.
- Tuning knobs trade recall against latency and memory.
- **Metadata filters** (tenant, access) narrow results but interact with the index, so test very selective filters.
- Scale out with sharding and read replicas. Cut memory with quantization.

## Example
```text
Exact scan       slow    recall 100%
ANN, low effort  fast    recall lower
ANN, high effort medium  recall near exact
```
- Illustrative. Build a small labelled test set, measure recall@k against exact search, and pick the cheapest setting that meets your quality target.

## Watch Out
- Do not tune only for latency. Faster but worse retrieval hurts answers.
- Changing the embedding model means re-embedding everything.

## Key Takeaways
- ANN trades a little recall for big speed.
- Measure recall against exact search before trusting the speedup.
- Use two stages: fast candidates, then a reranker.

## Remember
Approximate indexes buy speed with recall, so measure recall first.
