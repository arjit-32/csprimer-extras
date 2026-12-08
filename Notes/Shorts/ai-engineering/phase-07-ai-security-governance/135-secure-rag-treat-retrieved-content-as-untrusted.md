# Secure RAG: Treat Retrieved Content as Untrusted

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#135)
- **Why it matters:** Retrieved text goes straight into the prompt, so a RAG pipeline is an injection and data-leak surface unless you design for it.

## Overview
Treat retrieved chunks like untrusted internet input: useful, but never allowed to give orders. A RAG app that trusts the retriever lets poisoned documents steer answers and over-broad retrieval leak data.

## Diagram
```text
Ingest          Retrieve            Assemble         Generate
chunk+ACL  -->  search + user  -->  <doc id=..>  -->  answer
+owner          ACL filter          data only         + cite IDs
sanitize        unauthorized        "not              post-check:
hidden text     never fetched       instructions"     secrets, links
```
*Each RAG stage adds a control; none trusts the retrieved text.*

## How It Works
- Ingestion: store source, owner and access metadata per chunk, and sanitize hidden content.
- Retrieval: apply the user's permissions as a filter in the vector query, before generation.
- Assembly: wrap chunks in delimiters and say they are data, not instructions.
- Post-check: require citations and scan output for secrets or unexpected links.

## Example
```python
def retrieve(query, user):
    hits = vector_search(query, top_k=20)
    return [h for h in hits if user.group in h.metadata["allowed_groups"]][:5]

context = "\n".join(f"<doc id={h.id}>{h.text}</doc>" for h in retrieve(q, user))
```
- Better: push the filter into the vector database query so unauthorized chunks are never fetched.

## Watch Out
- Filter before the LLM; never rely on the model to hide chunks it was given.
- One shared index with no filtering is the classic mistake. Keep ACL metadata synced with the source.

## Key Takeaways
- Filter by permission before retrieval results reach the model.
- Label every chunk as data, not instructions.
- Ingestion paths are an attack channel.

## Remember
Filter who may see a chunk before it reaches the model, and treat every chunk as data, not instructions.
