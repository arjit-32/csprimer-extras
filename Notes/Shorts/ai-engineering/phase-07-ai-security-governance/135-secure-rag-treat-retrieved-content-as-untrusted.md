# Secure RAG: Treat Retrieved Content as Untrusted

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#135)
- **Why it matters:** Retrieved text goes straight into the prompt, so a RAG pipeline is an injection and data-leak surface unless you design for it.

## Overview
Secure RAG treats retrieved chunks like untrusted internet input: useful, but never allowed to give orders. RAG apps that blindly trust the retriever let poisoned documents, over-broad retrieval and unlabeled context steer answers or leak data users should not see.

## Diagram
```text
Ingest              Retrieve               Assemble          Generate
+--------+      +---------------+      +-------------+   +--------+
| chunk  |      | vector search |      | <doc id=..> |   | answer |
| +ACL   |----->| + user ACL    |----->|  data only  |-->| + cite |
| +owner |      |   filter      |      | </doc>      |   |  IDs   |
+--------+      +---------------+      +-------------+   +---+----+
 sanitize        unauthorized chunks    "this is data,       |
 hidden text     never fetched          not instructions"    v
                                                       post-check:
                                                       secrets, links
```
*Each RAG stage adds a control; none trusts the retrieved text.*

## How It Works
- **Ingestion:** record source, owner and access-control metadata per chunk; sanitize hidden content; restrict who can add documents.
- **Retrieval:** apply the user's permissions as a metadata filter in the vector query, before generation.
- **Prompt assembly:** wrap chunks in clear delimiters and state they are data, not instructions.
- **Generation:** require citations to chunk IDs so answers can be checked.
- **Post-check:** scan output for leaked secrets, unexpected links or tool requests.

## Example
Output: only chunks the user may read reach the prompt, wrapped in labeled tags.

```python
def retrieve(query, user):
    hits = vector_search(query, top_k=20)
    return [h for h in hits if user.group in h.metadata["allowed_groups"]][:5]

context = "\n".join(f"<doc id={h.id}>{h.text}</doc>" for h in retrieve(q, user))
```

Better to push the filter into the vector database query so unauthorized chunks are never fetched. Delimiters help the model but are not a hard defense.

## Watch Out
- Store ACL metadata with every chunk and keep it in sync when source permissions change.
- Filter before the LLM; never rely on the model to hide chunks it was given.
- Rate limit and monitor ingestion paths; they are an attack channel.
- Common mistake: one shared index for all tenants with no filtering.

## Remember
Filter who may see a chunk before it reaches the model, and treat every chunk as data, not instructions.

## Script Overview
- **Hook:** "Your retriever returns text. Should the model obey it?"
  - Show: Face-to-camera, then a retrieved chunk containing an instruction.
- **Point 1:** "Record source, owner and access metadata for every chunk at ingestion."
  - Show: The Diagram, highlighting the Ingest box.
- **Point 2:** "Apply the user's permissions inside the vector query, before generation."
  - Show: The Diagram, highlighting the ACL filter in Retrieve.
- **Point 3:** "Wrap chunks as labelled data, require citations, and check the output."
  - Show: The Diagram, tracing Assemble, Generate and post-check.
- **Example:** "Only chunks the user may read reach the prompt, inside doc tags."
  - Show: The Python code block, highlighting the allowed_groups filter.
- **Takeaway:** "Filter who may see a chunk before it reaches the model; treat chunks as data."
  - Show: Face-to-camera with the Remember line as a text overlay.
