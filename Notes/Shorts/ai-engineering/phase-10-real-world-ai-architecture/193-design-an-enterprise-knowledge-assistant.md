# Design an Enterprise Knowledge Assistant

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#193)
- **Why it matters:** This is the flagship real-world AI system: it combines retrieval, security, evaluation and operations.

## Overview
Employees need answers from scattered documents. A model alone does not know company data and may invent answers; search alone does not synthesize. An enterprise assistant combines both with access control, citations and monitoring, like an analyst who only opens files you may see and cites the page.

## Diagram
```text
 Sources --> Ingest (jobs: parse, chunk, embed, ACL metadata)
                   |
                   v
             +-----------+
 User -----> | Retrieval |  hybrid search, filtered by entitlements
 (auth)      +-----------+
                   | passages
                   v
         Grounded prompt --> LLM --> answer + citations
                   |
        Eval + monitoring (quality, freshness, cost)
```
*Ingestion, entitlement-filtered retrieval, grounded generation and monitoring.*

## How It Works
- **Ingestion:** connectors pull documents, parse, chunk, embed and store with metadata (source, owner, access groups, updated time); runs as background jobs and syncs deletions.
- **Retrieval:** hybrid keyword plus vector search, filtered by the user's entitlements, optionally reranked.
- **Generation:** prompt with retrieved passages, answer only from them and cite; refuse when evidence is missing.
- **Safety:** prompt-injection defences for retrieved text, output checks, no data leaving allowed boundaries.
- **Operations:** evaluation set, feedback, monitoring of retrieval quality, latency, cost and freshness.

## Example
- **Ingestion + sync**: Stale or deleted docs shown
- **ACL metadata**: Data leaks
- **Retrieval + rerank**: Wrong or no answer
- **Grounded prompt + citations**: Unverifiable answers
- **Eval + monitoring**: Silent decay

## Watch Out
- Index syncs and removals must be reliable, since documents change and get deleted.
- Enforce access control at retrieval time using entitlements synced from source systems.
- Evaluate retrieval and answers separately with a curated question set.
- Do not ingest everything without quality filtering or ownership; outdated documents pollute answers. Show citations so users can verify.

## Remember
An enterprise assistant is retrieval plus grounded generation, wrapped in access control, citations and monitoring.

## Script Overview
- **Hook:** "Your company's knowledge is scattered, and a plain chatbot does not know it."
  - Show: face-to-camera with a text overlay: docs, wikis, tickets
- **Point 1:** "Ingest documents with access metadata, and keep the index in sync."
  - Show: the diagram, highlighting the ingest box
- **Point 2:** "Retrieve with the user's entitlements, then answer only from passages, with citations."
  - Show: the diagram, highlighting retrieval and grounded prompt
- **Point 3:** "Defend against injection, and monitor quality, freshness and cost."
  - Show: the diagram, highlighting the monitoring line
- **Example:** "Each component, and what breaks if it is missing."
  - Show: the Example list on screen, one row revealed at a time
- **Takeaway:** "Retrieval, grounding, access control, citations and monitoring, together."
  - Show: face-to-camera with the Remember line as text overlay
