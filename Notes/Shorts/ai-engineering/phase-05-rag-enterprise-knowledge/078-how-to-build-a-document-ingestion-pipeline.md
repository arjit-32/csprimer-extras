# How to Build a Document Ingestion Pipeline

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#78)
- **Why it matters:** Retrieval can only find what ingestion put in the index, so ingestion quality caps answer quality.

## Overview
Enterprise documents live in drives, wikis, tickets and emails, in many formats, and they change. A one-off script breaks when a file is updated, fails halfway or runs twice, leaving duplicates, missing documents and no record of what is indexed.

## Diagram
```text
fetch --> parse/clean --> chunk --> embed --> upsert by doc ID
  |                                                      |
  | hash unchanged?                                      v
  +--> skip                                  status: indexed / failed
```
*Each stage is idempotent, and every document's status is recorded.*

## How It Works
- Fetch: pull documents with an ID, a version or hash, and permissions.
- Parse and clean: extract text and structure (headings, pages, tables), remove headers, footers and navigation.
- Chunk and embed: split text and create vectors in batches.
- Upsert by stable ID so rerunning replaces instead of duplicating.
- Record status per document (indexed, failed, reason) so failures are visible and retryable.

## Example
Idempotent by content hash:

```python
import hashlib

def ingest(doc):
    h = hashlib.sha256(doc.text.encode()).hexdigest()
    if store.get_hash(doc.id) == h:
        return "skipped"          # unchanged
    chunks = chunk(doc.text)
    index.upsert(doc.id, chunks)   # replaces old chunks
    store.set_hash(doc.id, h)
    return "indexed"
```

Running twice on the same document returns "indexed" then "skipped": same input, same result, no duplicates.

## Watch Out
- Run as background jobs with retries, not inside a web request.
- Make each step idempotent so a crash can be safely re-run.
- Surface failures; silent skips are the worst bug.
- Carry permissions and source metadata through from the start; adding them later is painful. You must be able to answer "is document X indexed, and which version?"

## Remember
Ingestion must be idempotent, observable and permission-aware, because retrieval can only find what it indexed.

## Script Overview
- **Hook:** "A script that dumps files into a vector store breaks on the first update."
  - Show: Face-to-camera, then a terminal showing duplicate search results.
- **Point 1:** "Fetch, parse, clean, chunk, embed, and upsert by stable ID."
  - Show: Diagram: the top row.
- **Point 2:** "Make every step idempotent so reruns never create duplicates."
  - Show: Diagram: the skip branch.
- **Point 3:** "Track per-document status and carry permissions from the start."
  - Show: Text overlay: 'Status + permissions per document'.
- **Example:** "A content hash makes the second run return skipped."
  - Show: Code block from Example, then a terminal printing indexed, then skipped.
- **Takeaway:** "Ingestion must be idempotent, observable and permission-aware, because retrieval can only find what it indexed."
  - Show: Face-to-camera with the Remember line as a text overlay.
