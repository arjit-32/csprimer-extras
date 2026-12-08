# How to Build a Document Ingestion Pipeline

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#78)
- **Why it matters:** Retrieval can only find what ingestion put in the index, so ingestion quality caps answer quality.

## Overview
Enterprise documents live in many places and formats, and they change. A one-off script breaks when a file is updated, fails halfway or runs twice, leaving duplicates, gaps and no record of what is indexed.

## Diagram
```text
fetch --> parse/clean --> chunk --> embed --> upsert by doc ID
  |                                                      |
  | hash unchanged?                                      v
  +--> skip                                  status: indexed / failed
```
*Each stage is idempotent, and every document's status is recorded.*

## How It Works
- Fetch each document with a stable ID, a version or hash, and its permissions.
- Parse, clean, chunk and embed in batches.
- Upsert by stable ID so a rerun replaces instead of duplicating.
- Record status per document (indexed, failed, reason) so failures are visible and retryable.

## Example
```python
def ingest(doc):
    h = hashlib.sha256(doc.text.encode()).hexdigest()
    if store.get_hash(doc.id) == h:
        return "skipped"                # unchanged
    index.upsert(doc.id, chunk(doc.text))   # replaces old chunks
    store.set_hash(doc.id, h)
    return "indexed"
```
- Run twice on the same document: "indexed", then "skipped". No duplicates.

## Watch Out
- Run as background jobs with retries, not inside a web request; silent skips are the worst bug.
- Carry permissions and source metadata through from the start, because adding them later is painful.

## Key Takeaways
- Ingestion must be idempotent so reruns are safe.
- Track a status per document so you can answer "is it indexed, and which version?"
- Retrieval can only find what ingestion indexed.

## Remember
Ingestion must be idempotent, observable and permission-aware.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Red Hat: three-stage RAG ingestion pipeline (parse and chunk, embed, store)](https://developers.redhat.com/articles/2026/07/28/build-distributed-rag-pipeline-ray-data-openshift-ai) · credit: Red Hat Developer
