# Scaling Vector Search for Large Knowledge Bases

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#186)
- **Why it matters:** Brute-force search over millions of vectors is too slow; large knowledge bases need indexes and smart filtering.

## Overview
Exact search compares the query to every vector, which is fine for thousands but slow for tens of millions; memory and latency also grow with scale. Large knowledge bases use indexes that trade a little accuracy for large speedups, like a map to the right shelves instead of checking every book.

## Diagram
```text
 query --> embed --> +-------------------+  top ~100  +----------+
                     | ANN index (HNSW)  | ---------> | Reranker |
                     | + access filter   | candidates | (slower, |
                     +-------------------+            | precise) |
                       |  shards (by tenant            +----------+
                       v  or hash), replicas                |
                  approximate nearest vectors               v
                  (fast, recall < 100%)                top 5 to LLM
```
*A fast approximate index narrows candidates; a reranker picks the best few.*

## How It Works
- **ANN indexes** (for example HNSW graphs, IVF clusters) find approximately nearest neighbors without scanning everything.
- Tuning knobs trade recall (how many true neighbors you find) against latency and memory.
- **Metadata filtering** (tenant, department, access) narrows candidates; it interacts with the index, so test it, especially very selective filters.
- **Reduce memory** with quantization or smaller embedding dimensions.
- **Scale out** by sharding (by tenant or hash) and replicating for reads; use two-stage retrieval (fast candidates, then a reranker).

## Example
Illustrative trade-off only:

- **Exact scan**: Latency: slow; Recall: 100%
- **ANN, low effort**: Latency: fast; Recall: lower
- **ANN, high effort**: Latency: medium; Recall: close to exact

To tune: build a small labelled test set, measure recall@k against exact search, and pick the cheapest setting that meets your quality target.

## Watch Out
- Do not tune only for latency; faster but worse retrieval hurts answers.
- Always apply access filters at query time, never after generation.
- Changing the embedding model means re-embedding and migrating index versions.
- Consider hybrid search (keyword plus vector) for exact terms like IDs.

## Remember
Approximate indexes buy speed with a little recall, so measure recall before you trust the speedup.

## Script Overview
- **Hook:** "Searching ten million vectors one by one is far too slow."
  - Show: face-to-camera with a text overlay: 10,000,000 comparisons
- **Point 1:** "ANN indexes like HNSW find approximate neighbors without scanning everything."
  - Show: the diagram, highlighting the ANN index box
- **Point 2:** "Tuning trades recall against latency and memory, so measure recall at k."
  - Show: hand-drawn latency-versus-recall tradeoff list from the Example
- **Point 3:** "Filter by access at query time, and shard or rerank to scale."
  - Show: the diagram, highlighting the filter, shards and reranker
- **Example:** "Exact scan is slow at full recall; ANN is faster at slightly lower recall."
  - Show: the Example trade-off list on screen
- **Takeaway:** "Speed costs a little recall, so measure it."
  - Show: face-to-camera with the Remember line as text overlay
