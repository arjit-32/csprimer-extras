# Why Document Versioning Matters in RAG

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#98)
- **Why it matters:** Without versions, the assistant may quote an outdated policy as if it were current.

## Overview
Policies change. If old and new versions sit in the index together, both look relevant and the model may cite the old one. In regulated settings, being unable to say which version produced an answer is also a compliance problem.

## Diagram
```text
 BEFORE                          AFTER v5 arrives
 +------------------+            +------------------+
 | leave-policy v4  |            | leave-policy v4  |
 | status: current  |   ---->    | status: superseded
 +------------------+            +------------------+
                                 | leave-policy v5  |
 default query:                  | status: current  |
 filter status=current           +------------------+
 -> sees v4                      filter status=current
                                 -> sees v5 only
```
*Marking the old version superseded keeps default searches on the current one.*

## How It Works
- Give each document a stable ID and a version number or effective date.
- Store version, status (current/superseded) and effective dates on every chunk.
- Filter to current by default at query time.
- Keep old versions, clearly marked, if auditing or historical questions require it.
- Record which version each answer used.

## Example
```python
chunk_id = f"{doc_id}:v{version}:c{n}"      # "leave-policy:v4:c7"
meta = {"doc": doc_id, "version": 4, "status": "current",
        "effective_from": "2026-01-01"}
hits = index.query(vec, filter={"status": "current"})
```
When v5 arrives, v4's chunks become superseded and v5's are added as current. Default searches only see current.

## Watch Out
- Decide whether to delete old versions or retain them for audit; both are valid.
- Historical questions ("what was the policy in 2024?") need effective-date filters.
- Make the status flip atomic enough that users never see both versions or neither.
- Detect versions from source systems, not file names alone.
- Common mistake: re-uploading a file under a new name so both copies live in the index.

## Remember
In RAG an outdated document is not just stale; it is a confident wrong answer waiting to happen.

## Script Overview
- **Hook:** "The policy changed last month, yet your AI quotes the old one with confidence."
  - Show: Face to camera, then text overlay: v4 still answering.
- **Point 1:** "Add a new version without marking the old one and both stay retrievable."
  - Show: The Diagram's BEFORE column.
- **Point 2:** "Give documents stable IDs, and store version, status and effective date per chunk."
  - Show: The meta dict in the Example code block.
- **Point 3:** "Filter to current by default, and record which version each answer used."
  - Show: The Diagram's AFTER column.
- **Example:** "Leave policy v4 becomes superseded and v5 current, but auditors can still query v4."
  - Show: The Python code block with the chunk ID format highlighted.
- **Takeaway:** "An outdated document is a confident wrong answer waiting to happen."
  - Show: Face to camera with the line as a text overlay.
