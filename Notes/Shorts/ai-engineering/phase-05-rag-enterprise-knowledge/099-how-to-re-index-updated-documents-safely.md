# How to Re-Index Updated Documents Safely

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#99)
- **Why it matters:** Updates must replace old chunks without downtime, duplicates or half-updated documents.

## Overview
Delete-then-add leaves a window with no content; add-without-delete leaves stale chunks; a crash in the middle leaves a mixed document. The fix is to build the new version beside the old and switch over.

## Diagram
```text
 1. STAGE            2. FLIP              3. CLEANUP
 v4 current          v4 old               v4 deleted
 v5 staged     ->    v5 current     ->    v5 current
 users see v4        users see v5         users see v5

 crash after 1: still serves v4
 crash after 2: just re-run cleanup
```
*New chunks are built beside the old ones, then switched over.*

## How It Works
- Detect change by comparing a content hash or modified timestamp.
- Parse, chunk and embed the new version fully, and write it as staged.
- Flip: mark the new chunks current and the old ones superseded.
- Delete the superseded chunks afterwards, or after a retention period.

## Example
```python
def reindex(doc):
    index.upsert(chunks(doc, doc.version), status="staged")
    index.set_status(doc.id, doc.version, "current")     # flip
    index.delete(doc.id, version_lt=doc.version)         # cleanup
```
Every step is retry-safe, and a crash at any point leaves a consistent state.

## Watch Out
- Hash chunk text so unchanged chunks are not re-embedded, and queue updates so bursts do not overwhelm the embedding API.
- Changing the embedding model or chunking needs a full side-by-side re-index, then a switch.

## Key Takeaways
- Build the new version beside the old, then flip.
- Make every step idempotent.
- Never delete first.

## Remember
Never tear down the old version before the new one is ready, and make every step idempotent.
