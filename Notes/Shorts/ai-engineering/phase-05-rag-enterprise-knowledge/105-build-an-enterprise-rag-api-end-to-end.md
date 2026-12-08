# Build an Enterprise RAG API End to End

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#105)
- **Why it matters:** Putting every stage together shows how ingestion, retrieval, permissions and generation connect.

## Overview
Individual RAG pieces work in notebooks, but an enterprise needs one coherent service handling updates, permissions, citations, abstention and evaluation together. Two paths share one index: the write path keeps knowledge fresh and the read path answers securely.

## Diagram
```text
 WRITE PATH                       READ PATH
 change detect (hash)             auth -> tenant + groups
        v                                v
 chunk + embed                    rewrite query (optional)
        v                                v
 staged upsert                    hybrid search + filters
 (tenant, ACL, version)                  v
        |                         rerank -> top 4
        |                                v
        |                         score too low? -> abstain
        |                                v
        +--> shared index <---    grounded LLM + citations
                                         v
                                  answer + sources + log
```
*Two paths share one index: writes keep it fresh, reads answer securely.*

## How It Works
- Write path: hash-based change detection, chunking, embedding, staged upsert with tenant, ACL and version metadata.
- Read path starts with authentication; tenant and groups come from the server.
- Retrieve: optionally rewrite the query, hybrid search with filters, rerank.
- Gate: if the best score is too low, abstain without calling the LLM.
- Generate with a grounding prompt, validate citations, return answer plus sources, and log the trace.
- Operate: evaluation suite, deletion and re-index jobs, monitoring.

## Example
```python
@app.post("/ask")
def ask(body: Ask, user=Depends(current_user)):
    q = rewrite(body.history, body.question)
    hits = hybrid_search(q, tenant=user.tenant, groups=user.groups, k=30)
    top = rerank(q, hits)[:4]
    if not top or top[0].score < THRESHOLD:
        return {"answer": "I couldn't find this in the documents.", "sources": []}
    answer = llm(grounded_prompt(q, top))
    return {"answer": answer, "sources": validated_sources(answer, top)}
```
Each line maps to an earlier topic: rewrite (#103), hybrid (#93), tenancy and permissions (#101-#102), rerank (#94), abstain (#96), citations (#97).

## Watch Out
- Keep ingestion off the request path; use queues and retries.
- Log question, rewritten query, retrieved IDs, scores and answer per request.
- Budget latency per stage; the LLM usually dominates, so stream if you can.
- Common mistake: building the demo path and skipping permissions, deletion and evaluation.

## Remember
A production RAG system is not a prompt; it is ingestion, secure retrieval, grounded generation and evaluation working together.

## Script Overview
- **Hook:** "You know every piece of RAG. What does the whole service actually look like?"
  - Show: Face to camera, then the Diagram appearing.
- **Point 1:** "Two paths share one index: a write path for freshness, a read path for answers."
  - Show: The Diagram's two columns.
- **Point 2:** "The read path authenticates, filters, searches, reranks, applies a threshold, then generates."
  - Show: Trace the right column of the Diagram.
- **Point 3:** "Validate citations, log the trace, and run evaluation on every change."
  - Show: Text overlay: log, validate, evaluate.
- **Example:** "An ask endpoint chains rewrite, search, rerank, abstain and a cited answer."
  - Show: The FastAPI code block, highlighting each earlier topic number.
- **Takeaway:** "A production RAG system is ingestion, secure retrieval, grounded generation and evaluation working together."
  - Show: Face to camera with the line as a text overlay.
