# Why Query and Document Embeddings Must Be Compatible

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#88)
- **Why it matters:** Mixing embedding models or settings silently breaks search with no error message.

## Overview
Each embedding model builds its own private map of meaning, and coordinates from one mean nothing on another. Embed documents with model A and queries with model B and you still get results, just meaningless ones.

## How It Works
- Use the same model and version for documents and queries.
- Matching dimensions are not enough; different models with the same size are still incompatible.
- Some models want different prefixes or task types for queries and documents, so follow the model's docs.
- Similarity metric and normalisation must match what the model was built for.
- Changing the model means re-embedding the whole corpus.

## Example
```python
MODEL = "embed-v2"                     # your provider's model name
index.upsert(vec, meta={"embed_model": MODEL})

hits = index.query(embed(q, MODEL), top_k=5)
assert all(h.meta["embed_model"] == MODEL for h in hits)
```
Storing the model name with each vector lets you detect a mixed index.

## Watch Out
- Migrate by building a new index with the new model, testing, then switching; never mix.
- Pin model versions where possible, because deprecations can force re-embedding.

## Key Takeaways
- Queries and documents must use the same embedding model.
- A mismatch fails silently, with plausible-looking results.
- Changing models means a full re-embed into a new index.

## Remember
Query and document vectors must come from the same model, or search fails silently.
