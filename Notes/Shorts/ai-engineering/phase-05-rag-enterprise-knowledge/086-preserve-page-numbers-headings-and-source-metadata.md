# Preserve Page Numbers, Headings and Source Metadata

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#86)
- **Why it matters:** Metadata makes citations, filtering, permissions and debugging possible later.

## Overview
A chunk of raw text with no origin cannot be cited, filtered by department, restricted by permission, or traced back when it is wrong. Adding metadata later means re-ingesting everything.

## How It Works
- During parsing, capture document ID, title, page number and heading path.
- Capture business fields: department, type, date, language, version.
- Capture access control: which users or groups may read it.
- Store all of it alongside the vector in the index.
- Optionally prepend the heading path to chunk text before embedding so context travels with it.

## Example
A chunk record:

```python
chunk = {
    "id": "refund-policy:v3:p4:c2",
    "text": "Refunds take 5 business days.",
    "meta": {"doc": "refund-policy.pdf", "page": 4,
             "section": "Refunds", "version": 3,
             "acl": ["all-staff"]},
}
```

A stable ID encoding document, version, page and chunk number makes updates and deletions precise.

## Watch Out
- Decide the metadata schema before ingestion at scale.
- Permissions metadata is essential for secure retrieval (#101); stable IDs enable re-indexing and deletion (#99, #100).
- Check your vector store's limits on metadata size and filterable field types.
- Losing page numbers during parsing means you cannot cite later.

## Remember
Capture source, page, heading and permissions at ingestion, because you cannot cheaply add them later.

## Script Overview
- **Hook:** "Your RAG answer is right, but you cannot say where it came from."
  - Show: Face-to-camera, then an answer with a big question mark where a citation should be.
- **Point 1:** "Capture document, page, heading path, version and access control while parsing."
  - Show: Text overlay: the metadata fields as a list.
- **Point 2:** "Store metadata with each vector, and use stable chunk IDs."
  - Show: Code block: the id and meta fields.
- **Point 3:** "Fix the schema early, since adding it later means re-ingesting everything."
  - Show: Text overlay: 'Schema first, then ingest'.
- **Example:** "One chunk record with ID, text, page, section, version and ACL."
  - Show: Code block from Example, highlighting the stable ID format.
- **Takeaway:** "Capture source, page, heading and permissions at ingestion, because you cannot cheaply add them later."
  - Show: Face-to-camera with the Remember line as a text overlay.
