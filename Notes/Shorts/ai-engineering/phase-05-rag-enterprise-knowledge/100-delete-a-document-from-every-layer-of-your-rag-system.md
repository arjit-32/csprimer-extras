# Delete a Document from Every Layer of Your RAG System

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#100)
- **Why it matters:** Deleting from the vector index alone leaves copies elsewhere, which is a privacy and compliance risk.

## Overview
A user requests deletion, a contract expires, or a leaked file must be purged. If the original is deleted but its chunks, vectors, caches and logs remain, the assistant can still reveal the content. A document leaves traces in many layers, like a photo copied into several folders.

## Diagram
```text
 delete_document("doc-42")
        |
        +--> raw file storage
        +--> extracted text
        +--> chunk store
        +--> vector index
        +--> keyword index
        +--> caches (answers, embeddings)
        +--> logs / analytics
        +--> backups (per retention policy)

 verify: search known phrase -> nothing returns
```
*One document ID must reach every layer that holds a derived copy.*

## How It Works
- Layers: raw file storage, extracted text, chunk store, vector index, keyword index, caches (answers, embeddings), logs and analytics, backups.
- Use stable document IDs and keep a map from document to every derived artifact.
- Delete by document ID from each store, not by guessing.
- Invalidate caches that may hold answers built from the document.
- Verify by searching for known text and confirming nothing returns; record the deletion for audit.

## Example
```python
def delete_document(doc_id):
    index.delete(filter={"doc": doc_id})      # vectors + keyword index
    chunk_store.delete(doc_id)
    raw_store.delete(doc_id)
    cache.invalidate_tag(f"doc:{doc_id}")
    audit.log("deleted", doc_id)
```
Each line targets a different layer. If one fails the job must retry; partial deletion is the real danger.

## Watch Out
- Make deletion a retried, tracked job with per-layer status.
- Backups and logs may need a retention or purge policy; agree it with legal or compliance.
- Some vector stores mark deletions and remove them later; check how yours behaves.
- Test end to end in CI with a canary document.
- Common mistake: deleting the file but forgetting the cache or keyword index.

## Remember
Deletion is complete only when every layer is clean; a half-deleted document is a data leak.

## Script Overview
- **Hook:** "You deleted the confidential file, yet your AI can still quote it."
  - Show: Face to camera, then terminal showing the AI quoting the deleted text.
- **Point 1:** "One document lives as file, text, chunks, vectors, keyword entries, caches, logs and backups."
  - Show: The Diagram's list of layers.
- **Point 2:** "Keep a stable document ID on everything derived, and delete by ID from every layer."
  - Show: Text overlay: doc ID on every artifact.
- **Point 3:** "Invalidate caches, then verify by searching for a known phrase."
  - Show: The verify line at the bottom of the Diagram.
- **Example:** "A delete routine calls each store, with retries and an audit log."
  - Show: The Python code block, highlighting each store call.
- **Takeaway:** "Deletion is complete only when every layer is clean; a half-deleted document is a data leak."
  - Show: Face to camera with the line as a text overlay.
