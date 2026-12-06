# Retries, Idempotency and Duplicate Job Delivery

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#182)
- **Why it matters:** Queues deliver messages at least once, so jobs run twice unless you design for it.

## Overview
Workers crash, networks drop and acknowledgements get lost, so most queues guarantee at-least-once delivery: a message may arrive more than once. Without idempotency, a retried job might send two emails, charge twice or duplicate every chunk in your vector store.

## Diagram
```text
 Queue --job 42--> Worker --> done(42)? --yes--> skip, return result
   ^                            |no
   |  ack lost / crash          v
   +--- redelivers job 42    upsert chunks by ID "doc:i"
                                |
                                v
                             mark_done(42)
```
*A redelivered job hits the done check, or overwrites by deterministic ID.*

## How It Works
- Idempotent means doing it twice has the same effect as once, like pressing an elevator button repeatedly.
- Give each job a unique ID (or a client-supplied idempotency key) and check whether it already completed; if so, return the stored result.
- Make side effects idempotent: upsert by a deterministic key instead of insert, and use conditional writes.
- Retry transient failures (timeouts, rate limits) with exponential backoff and jitter up to a maximum; send repeated failures to a dead-letter queue.
- Do not retry permanent errors such as bad input.

## Example
```python
def handle(job):
    if db.is_done(job["id"]):
        return                      # duplicate delivery
    chunks = embed(job["doc"])
    vector_db.upsert(ids=[f"{job['doc_id']}:{i}" for i in range(len(chunks))],
                     items=chunks)  # same IDs, so no duplicates
    db.mark_done(job["id"])
```
Deterministic chunk IDs mean a second run overwrites instead of duplicating, and the done check skips repeat work. A crash between upsert and mark_done is safe because upserting again is harmless.

## Watch Out
- A duplicate LLM job is also a duplicate bill; store results to avoid recomputation.
- Never blindly retry non-idempotent actions such as sending messages or payments from an agent tool.
- Expose idempotency keys on public create endpoints, and alert on the dead-letter queue.
- Set visibility or ack timeouts longer than your slowest job.

## Remember
Assume every job may be delivered twice, and make running it twice harmless.

## Script Overview
- **Hook:** "Your queue delivered the same job twice, and the customer was charged twice."
  - Show: face-to-camera with a text overlay: Charged x2
- **Point 1:** "Most queues are at-least-once, so duplicates are normal, not a bug."
  - Show: the diagram, highlighting the redelivery arrow
- **Point 2:** "Use job IDs or idempotency keys, and check before doing the work."
  - Show: the diagram, highlighting the done check
- **Point 3:** "Upsert with deterministic IDs, retry transient errors with backoff, and use a dead-letter queue."
  - Show: text overlay: upsert, backoff plus jitter, dead-letter queue
- **Example:** "Chunk IDs built from doc and index mean a rerun overwrites instead of duplicating."
  - Show: the handle() code block, highlighting the upsert IDs
- **Takeaway:** "Assume double delivery, and make it harmless."
  - Show: face-to-camera with the Remember line as text overlay
