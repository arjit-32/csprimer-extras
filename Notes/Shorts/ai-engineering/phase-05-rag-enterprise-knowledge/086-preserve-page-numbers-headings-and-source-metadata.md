# Preserve Page Numbers, Headings and Source Metadata

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#86)
- **Why it matters:** Metadata makes citations, filtering, permissions and debugging possible later.

## Overview
A chunk of raw text with no origin cannot be cited, filtered by department, restricted by permission, or traced back when it is wrong. Adding metadata later means re-ingesting everything.

## How It Works
- During parsing, capture document ID, title, page number and heading path.
- Capture business fields (department, type, date, language, version) and access control (which groups may read it).
- Store all of it alongside the vector.
- Optionally prepend the heading path to the chunk text before embedding so context travels with it.

## Example
```python
chunk = {
    "id": "refund-policy:v3:p4:c2",
    "text": "Refunds take 5 business days.",
    "meta": {"doc": "refund-policy.pdf", "page": 4, "section": "Refunds",
             "version": 3, "acl": ["all-staff"]},
}
```
- A stable ID encoding document, version, page and chunk makes updates and deletions precise.

## Watch Out
- Decide the metadata schema before ingesting at scale, and check your vector store's limits on filterable fields.
- Lose page numbers during parsing and you cannot cite later.

## Key Takeaways
- Capture source, page, heading, version and permissions at ingestion.
- Stable chunk IDs make updates and deletes precise.
- You cannot cheaply add metadata afterwards.

## Remember
Capture source, page, heading and permissions at ingestion, because you cannot cheaply add them later.
