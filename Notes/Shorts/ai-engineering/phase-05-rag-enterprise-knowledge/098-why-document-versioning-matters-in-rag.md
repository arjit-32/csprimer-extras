# Why Document Versioning Matters in RAG

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#98)
- **Why it matters:** Without versions, the assistant may quote an outdated policy as if it were current.

## Overview
Policies change. If old and new versions sit in the index together, both look relevant and the model may cite the old one. In regulated settings, not knowing which version produced an answer is also a compliance problem.

## Diagram
```text
 BEFORE                      AFTER v5 arrives
 leave-policy v4 current     leave-policy v4 superseded
                             leave-policy v5 current

 filter status=current       filter status=current
 -> sees v4                  -> sees v5 only
```
*Marking the old version superseded keeps default searches on the current one.*

## How It Works
- Give each document a stable ID and a version number or effective date.
- Store version, status (current or superseded) and dates on every chunk.
- Filter to current by default; keep old versions marked if you need audit or history.
- Record which version each answer used.

## Example
```python
chunk_id = f"{doc_id}:v{version}:c{n}"      # "leave-policy:v4:c7"
meta = {"doc": doc_id, "version": 4, "status": "current", "effective_from": "2026-01-01"}
hits = index.query(vec, filter={"status": "current"})
```
When v5 arrives, v4 becomes superseded and v5 is added as current.

## Watch Out
- Make the status flip atomic enough that users never see both versions or neither.
- Re-uploading a file under a new name leaves both copies live; detect versions from the source system, not file names.

## Key Takeaways
- Every chunk needs a version and a status.
- Default queries should see only current content.
- Record which version answered each question.

## Remember
In RAG an outdated document is not just stale; it is a confident wrong answer waiting to happen.
