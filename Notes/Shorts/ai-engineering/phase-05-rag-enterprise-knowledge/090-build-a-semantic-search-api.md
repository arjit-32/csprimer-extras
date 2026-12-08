# Build a Semantic Search API

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#90)
- **Why it matters:** Semantic search is the retrieval half of RAG, and exposing it as an API makes it testable.

## Overview
Before adding an LLM, check that retrieval returns the right chunks. A search endpoint tests that on its own and is reused later for RAG.

## Diagram
```text
GET /search?q=...&k=5
   |
   v
validate --> embed query --> vector store top-k (+ auth filter)
                                      |
                                      v
                    JSON: text, source, page, score
```
*The retrieval half of RAG, testable on its own.*

## How It Works
- Validate input: query length and a cap on the result limit.
- Embed the query with the same model used at ingestion.
- Query the vector store for top-k, with filters.
- Return text, source, page and score, and nothing the user may not see.

## Example
```python
@app.get("/search")
def search(q: str = Query(min_length=2, max_length=500), k: int = Query(5, le=20)):
    hits = index.query(embed(q), top_k=k)
    return [{"text": h.text, "source": h.meta["doc"],
             "page": h.meta["page"], "score": h.score} for h in hits]
```
`embed` and `index` are your own. The cap on `k` stops one request asking for thousands of results.

## Watch Out
- Apply authorization filters server-side, never trusting the client.
- Log queries and returned IDs for evaluation; return scores so you can add a minimum threshold later.

## Key Takeaways
- Test retrieval on its own before adding an LLM.
- Latency is one embedding call plus one vector search.
- Validate input and enforce permissions on the server.

## Remember
If plain semantic search does not return the right chunks, no LLM can save the answer.
