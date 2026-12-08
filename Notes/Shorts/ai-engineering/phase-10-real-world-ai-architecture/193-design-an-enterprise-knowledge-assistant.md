# Design an Enterprise Knowledge Assistant

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#193)
- **Why it matters:** This is the flagship real-world AI system: it combines retrieval, security, evaluation and operations.

## Overview
Employees need answers from scattered documents. A model alone invents answers, and search alone does not synthesize. The assistant combines both with access control, citations and monitoring, like an analyst who only opens files you may see and cites the page.

## Diagram
```text
 Sources -> ingest jobs (parse, chunk, embed, ACL metadata)
 User(auth) -> retrieval (hybrid, entitlement-filtered)
            -> grounded prompt -> LLM -> answer + citations
 eval + monitoring: quality, freshness, cost
```
*Ingestion, entitlement-filtered retrieval, grounded generation, monitoring.*

## How It Works
- **Ingestion:** background jobs parse, chunk and embed documents with metadata (source, owner, access groups, updated time), and sync deletions.
- **Retrieval:** hybrid keyword plus vector search, filtered by the user's entitlements, optionally reranked.
- **Generation:** answer only from retrieved passages, cite them, refuse when evidence is missing.
- **Operations:** evaluation set, feedback, and monitoring of retrieval quality, latency, cost and freshness.

## Example
```text
Ingestion + sync        -> else stale or deleted docs appear
ACL metadata            -> else data leaks
Retrieval + rerank      -> else wrong or no answer
Grounding + citations   -> else unverifiable answers
Eval + monitoring       -> else silent decay
```

## Watch Out
- Treat prompt injection in retrieved text as a threat.
- Evaluate retrieval and answers separately. Do not ingest everything without ownership or quality filtering.

## Key Takeaways
- It is RAG plus access control, citations and monitoring.
- Every layer prevents a specific failure.
- Reliable sync and deletion matter as much as the model.

## Remember
Retrieval plus grounded generation, wrapped in access control, citations and monitoring.
