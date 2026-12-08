# Build a Semantic Search API

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#90)
- **Why it matters:** Semantic search is the retrieval half of RAG, and exposing it as an API makes it testable.

## Overview
Before adding an LLM, you should be able to ask whether retrieval returns the right chunks. A search endpoint tests that on its own and can be reused later for RAG.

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
- Accept a query with optional filters and limit, and validate input (length, limit cap).
- Embed the query with the same model used at ingestion.
- Query the vector store for top-k with filters.
- Return text, source, page and score, and nothing the user may not see.

## Example
A small FastAPI sketch (`embed` and `index` are your own):

```python
from fastapi import FastAPI, Query
app = FastAPI()

@app.get("/search")
def search(q: str = Query(min_length=2, max_length=500), k: int = Query(5, le=20)):
    hits = index.query(embed(q), top_k=k)
    return [{"text": h.text, "source": h.meta["doc"],
             "page": h.meta["page"], "score": h.score} for h in hits]
```

Calling it returns a JSON list of the best chunks. Validation caps the limit so one request cannot ask for thousands of results.

## Watch Out
- Latency is one embedding call plus one vector search; cache query embeddings if queries repeat.
- Return scores so you can set a minimum threshold later (#96).
- Log queries and returned IDs for evaluation and debugging.
- Apply authorization filters server-side, never trusting the client, and check plain search is good before shipping RAG.

## Remember
If plain semantic search does not return the right chunks, no LLM can save the answer.

## Script Overview
- **Hook:** "Is your RAG failing because of the model, or because of the search?"
  - Show: Face-to-camera, then split-screen of a search request and its JSON results.
- **Point 1:** "Build search as its own endpoint: validate, embed, query, return."
  - Show: Diagram: the top row.
- **Point 2:** "Return text, source, page and score, and enforce permissions on the server."
  - Show: Diagram: the JSON output box.
- **Point 3:** "Log queries and results so you can evaluate retrieval."
  - Show: Text overlay: 'Log queries + returned IDs'.
- **Example:** "A FastAPI search route that returns the top chunks as JSON."
  - Show: Code block from Example, then a sample JSON response.
- **Takeaway:** "If plain semantic search does not return the right chunks, no LLM can save the answer."
  - Show: Face-to-camera with the Remember line as a text overlay.
