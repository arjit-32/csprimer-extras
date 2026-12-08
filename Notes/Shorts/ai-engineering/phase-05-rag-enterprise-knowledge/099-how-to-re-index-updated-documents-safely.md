# How to Re-Index Updated Documents Safely

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#99)
- **Why it matters:** Updates must replace old chunks without downtime, duplicates or half-updated documents.

## Overview
Documents change constantly. Deleting then re-adding leaves a window with no content; adding without deleting leaves stale chunks; a crash in the middle leaves a mixed document. The fix is to build the new version beside the old and switch over.

## Diagram
```text
 1. STAGE            2. FLIP              3. CLEANUP
 +-------------+    +-------------+      +-------------+
 | v4 current  |    | v4 old      |      | v4 deleted  |
 | v5 staged   | -> | v5 current  | ---> | v5 current  |
 +-------------+    +-------------+      +-------------+
  users see v4       users see v5         users see v5

 crash after 1: still serves v4
 crash after 2: just re-run cleanup
```
*New chunks are built beside the old ones, then switched over.*

## How It Works
- Detect change: compare a content hash or the source's modified timestamp with what you stored.
- Process the new version fully: parse, chunk, embed.
- Write the new chunks under a new version ID, marked not-yet-current (staged).
- Flip: mark new chunks current and old ones superseded.
- Delete the superseded chunks afterwards (or after a retention period).

## Example
```python
def reindex(doc):
    new_v = doc.version
    index.upsert(chunks(doc, new_v), status="staged")
    index.set_status(doc.id, new_v, "current")      # flip
    index.delete(doc.id, version_lt=new_v)          # cleanup
```
A crash after staging still serves the old version; a crash after the flip just means cleanup is re-run. Every step is retry-safe.

## Watch Out
- Make each step idempotent so retries are safe.
- Process updates through a queue so bursts do not overwhelm the embedding API.
- Hash chunk text to avoid re-embedding unchanged chunks.
- Changing the embedding model or chunking needs a full side-by-side re-index, then a switch.
- Common mistake: delete-then-insert, causing temporary missing answers.

## Remember
Never tear down the old version before the new one is ready, and make every step idempotent.

## Script Overview
- **Hook:** "A policy updates, and for thirty seconds your AI cannot answer about it at all."
  - Show: Face to camera, then a text overlay: delete then insert = gap.
- **Point 1:** "Delete-then-add leaves a gap, and add-without-delete leaves stale chunks."
  - Show: Text overlay showing both failure modes.
- **Point 2:** "Stage the new chunks, flip the status, then clean up the old ones."
  - Show: The Diagram, left to right.
- **Point 3:** "Hash content, so unchanged chunks are never re-embedded."
  - Show: Text overlay: hash match, skip embedding.
- **Example:** "A crash after staging serves the old version, and a crash after the flip just reruns cleanup."
  - Show: The reindex Python code block and the Diagram's crash notes.
- **Takeaway:** "Never tear down the old version before the new one is ready, and make every step idempotent."
  - Show: Face to camera with the line as a text overlay.
