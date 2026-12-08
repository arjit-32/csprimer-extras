# Build an Enterprise RAG API End to End

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#105)
- **Why it matters:** Putting every stage together shows how ingestion, retrieval, permissions and generation connect.

## Overview
The pieces work in notebooks, but an enterprise needs one service handling updates, permissions, citations, abstention and evaluation together. Two paths share one index: the write path keeps knowledge fresh, and the read path answers securely.

## Diagram
```text
 WRITE PATH                       READ PATH
 change detect (hash)             auth -> tenant + groups
 chunk + embed                    rewrite query (optional)
 staged upsert                    hybrid search + filters
 (tenant, ACL, version)           rerank -> top 4
        |                         score too low? -> abstain
        +--> shared index <---    grounded LLM + citations
                                  answer + sources + log
```
*Two paths share one index: writes keep it fresh, reads answer securely.*

## How It Works
- Write path: hash-based change detection, chunk, embed, staged upsert with tenant, ACL and version metadata.
- Read path: authenticate, then take tenant and groups from the server.
- Retrieve with hybrid search and filters, rerank, and abstain if the best score is too low.
- Generate with a grounding prompt, validate citations, and log the trace.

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

## Watch Out
- Keep ingestion off the request path, using queues and retries.
- Building only the demo path and skipping permissions, deletion and evaluation is the common mistake.

## Key Takeaways
- Production RAG is a write path plus a read path on one index.
- Security, abstention and citations are part of the request flow.
- Evaluation, deletion and re-index jobs keep it healthy.

## Remember
A production RAG system is not a prompt; it is ingestion, secure retrieval, grounded generation and evaluation working together.
