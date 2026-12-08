# Retries, Idempotency and Duplicate Job Delivery

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#182)
- **Why it matters:** Queues deliver messages at least once, so jobs run twice unless you design for it.

## Overview
Workers crash and acknowledgements get lost, so most queues guarantee at-least-once delivery: a message may arrive more than once. Without idempotency a retried job can send two emails, charge twice or duplicate every chunk in your vector store.

## Diagram
```text
 Queue --job 42--> Worker --> done(42)? --yes--> skip
   ^                              | no
   | ack lost / crash             v
   +-- redelivers job 42    upsert chunks by ID "doc:i"
                                  v
                             mark_done(42)
```
*A redelivered job hits the done check or overwrites by deterministic ID.*

## How It Works
- Idempotent means doing it twice has the same effect as once, like an elevator button.
- Give each job a unique ID and skip it if already done.
- Upsert by a deterministic key instead of insert.
- Retry transient errors with backoff and jitter up to a maximum, then send to a dead-letter queue. Do not retry bad input.

## Example
```python
def handle(job):
    if db.is_done(job["id"]):
        return                              # duplicate delivery
    chunks = embed(job["doc"])
    vector_db.upsert(ids=[f"{job['doc_id']}:{i}" for i in range(len(chunks))],
                     items=chunks)          # same IDs, no duplicates
    db.mark_done(job["id"])
```
- A crash between upsert and `mark_done` is safe because upserting again is harmless.

## Watch Out
- A duplicate LLM job is a duplicate bill. Store results to avoid recomputation.
- Never blindly retry non-idempotent actions like payments or sending messages from an agent tool.

## Key Takeaways
- Assume every job is delivered at least twice.
- Deterministic IDs and done-checks make reruns harmless.
- Cap retries and alert on the dead-letter queue.

## Remember
Assume every job may arrive twice, and make running it twice harmless.
