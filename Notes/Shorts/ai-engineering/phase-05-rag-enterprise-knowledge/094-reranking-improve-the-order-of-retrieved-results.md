# Reranking: Improve the Order of Retrieved Results

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#94)
- **Why it matters:** Retrieval is fast but rough; a reranker reorders the top candidates so the best ones reach the LLM.

## Overview
Embedding search compares a question and each chunk separately, so it is fast but approximate. The best chunk may sit at rank 12 while you only pass 4 to the LLM; a reranker looks closer at the top candidates and reorders them.

## Diagram
```text
 query --> retrieve 50 (fast, rough) --> cross-encoder scores (q, chunk)
                                               |
                                      sort, keep top 4 --> LLM prompt
```
*Retrieve wide and fast, then rerank narrow and careful.*

## How It Works
- Retrieve a generous candidate set, for example 20-100 chunks.
- A cross-encoder takes (question, chunk) as one input and outputs a relevance score, which catches finer matches than comparing two separate vectors.
- Sort by that score and keep the top few.
- Cost grows with the number of candidates, so cap them.

## Example
```python
candidates = hybrid_search(q, k=50)
scores = reranker.score([(q, c.text) for c in candidates])
ranked = [c for _, c in sorted(zip(scores, candidates), key=lambda p: p[0], reverse=True)]
context = ranked[:4]
```
The reranker is a model or API you choose. 50 chunks in, best 4 out.

## Watch Out
- It adds latency, so batch calls and cap candidates; weigh a hosted API against self-hosting for cost and privacy.
- Reranking only 5 candidates leaves nothing worth reordering.

## Key Takeaways
- Retrieval casts a wide net; reranking picks the best.
- Cross-encoders read the question and chunk together.
- Measure the gain on your own queries.

## Remember
Retrieve wide and fast, then rerank narrow and careful.
