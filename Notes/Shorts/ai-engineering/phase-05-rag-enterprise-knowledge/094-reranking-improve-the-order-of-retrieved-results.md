# Reranking: Improve the Order of Retrieved Results

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#94)
- **Why it matters:** Retrieval is fast but rough; a reranker reorders the top candidates so the best ones reach the LLM.

## Overview
Embedding search compares a question and each chunk separately, so it is fast but approximate. The best chunk may sit at rank 12 while you only pass 4 to the LLM. A reranker looks more closely at the top candidates and reorders them.

## Diagram
```text
 +---------+     +--------------+     +--------------------+
 | query   | --> | retrieve 50  | --> | cross-encoder      |
 +---------+     | (fast, rough)|     | scores (q, chunk)  |
                 +--------------+     +---------+----------+
                                                v
                                      +--------------------+
                                      | sort, keep top 4   |
                                      +---------+----------+
                                                v
                                           LLM prompt
```
*Retrieve wide and fast, then rerank narrow and careful.*

## How It Works
- Retrieve a generous candidate set, for example 20-100 chunks.
- A cross-encoder reranker takes (question, chunk) as one input and outputs a relevance score.
- Reading both together captures finer matching than comparing two separate vectors.
- Sort by that score and keep the top few.
- Cost grows with the number of candidates, so keep the candidate set bounded.

## Example
```python
candidates = hybrid_search(q, k=50)
scores = reranker.score([(q, c.text) for c in candidates])
ranked = [c for _, c in sorted(zip(scores, candidates),
                               key=lambda p: p[0], reverse=True)]
context = ranked[:4]
```
The reranker is a model or API you choose. 50 retrieved chunks are reordered and only the best 4 go into the prompt.

## Watch Out
- It adds latency (one model pass per candidate); batch calls and cap candidates.
- Hosted API or self-hosted model: weigh cost, latency and data privacy.
- It often improves precision noticeably, but measure on your own queries.
- Common mistake: reranking only 5 candidates, leaving nothing worth reordering.

## Remember
Retrieve wide and fast, then rerank narrow and careful.

## Script Overview
- **Hook:** "Search found the right paragraph, but ranked it twelfth, and you only send four."
  - Show: Text overlay: rank 12, top 4 cutoff line.
- **Point 1:** "Embedding search compares question and chunk as separate vectors: fast but rough."
  - Show: The first two boxes of the Diagram.
- **Point 2:** "A cross-encoder reads question and chunk together and scores the match."
  - Show: The cross-encoder box in the Diagram.
- **Point 3:** "It is slower, so cap the candidates and batch the calls."
  - Show: Text overlay: 50 candidates, one pass each.
- **Example:** "Retrieve fifty with hybrid search, rerank them, and send the best four."
  - Show: The Python code block, highlighting context = ranked[:4].
- **Takeaway:** "Retrieve wide and fast, then rerank narrow and careful."
  - Show: Face to camera with the line as a text overlay.
