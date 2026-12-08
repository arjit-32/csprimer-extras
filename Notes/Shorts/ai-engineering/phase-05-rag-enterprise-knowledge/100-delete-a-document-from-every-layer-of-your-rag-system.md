# Delete a Document from Every Layer of Your RAG System

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#100)
- **Why it matters:** Deleting from the vector index alone leaves copies elsewhere, which is a privacy and compliance risk.

## Overview
A user requests deletion, a contract expires, or a leaked file must be purged. If the original is gone but its chunks, vectors, caches and logs remain, the assistant can still reveal the content.

## Diagram
```text
 delete_document("doc-42")
        +--> raw file storage      +--> keyword index
        +--> extracted text        +--> caches (answers, embeddings)
        +--> chunk store           +--> logs / analytics
        +--> vector index          +--> backups (per retention policy)

 verify: search a known phrase -> nothing returns
```
*One document ID must reach every layer that holds a derived copy.*

## How It Works
- Use stable document IDs and keep a map from each document to its derived artifacts.
- Delete by ID from each store, and invalidate caches that hold answers built from it.
- Verify by searching for known text, and record the deletion for audit.
- Run it as a retried job with per-layer status.

## Example
```python
def delete_document(doc_id):
    index.delete(filter={"doc": doc_id})      # vectors + keyword index
    chunk_store.delete(doc_id)
    raw_store.delete(doc_id)
    cache.invalidate_tag(f"doc:{doc_id}")
    audit.log("deleted", doc_id)
```
If one layer fails, retry; partial deletion is the real danger.

## Watch Out
- Backups and logs need an agreed retention or purge policy, so involve legal or compliance.
- Some vector stores mark deletions and purge later, so check how yours behaves and test with a canary document.

## Key Takeaways
- A document leaves copies in many layers.
- Delete by ID everywhere, then verify.
- A half-deleted document is a data leak.

## Remember
Deletion is complete only when every layer is clean; a half-deleted document is a data leak.
