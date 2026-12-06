# Why Query and Document Embeddings Must Be Compatible

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#88)
- **Why it matters:** Mixing embedding models or settings silently breaks search with no error message.

## Overview
Each embedding model builds its own private map of meaning; coordinates from one mean nothing on another's. Embed documents with model A and queries with model B and the system still returns results, just meaningless ones.

## How It Works
- Use the same model and version for documents and queries.
- Dimensions must match or the database rejects the vector; matching dimensions across different models still does not work.
- Some models expect different prefixes or task types for queries versus documents; follow the model's docs.
- Normalisation and similarity metric (cosine, dot product) must match what the model was designed for.
- Changing the model means re-embedding the whole corpus.

## Example
Guarding against mismatch:

```python
MODEL = "embed-v2"          # name your provider gives

index.upsert(vec, meta={"embed_model": MODEL})

def search(q):
    hits = index.query(embed(q, MODEL), top_k=5)
    assert all(h.meta["embed_model"] == MODEL for h in hits)
    return hits
```

Storing the model name with each vector lets you detect a mixed index instead of silently returning bad results.

## Watch Out
- Record the embedding model and version in config and index metadata.
- Migrate by building a new index with the new model, testing, then switching; never mix.
- Provider model updates or deprecations can force re-embedding; pin versions where possible.
- Upgrading only the query model degrades results without any error.

## Remember
Query and document vectors must come from the same model, or search fails silently.

## Script Overview
- **Hook:** "You upgraded the query model and search quietly got worse, with no error."
  - Show: Face-to-camera, then a terminal returning results with no error message.
- **Point 1:** "Each embedding model has its own private space; vectors do not transfer."
  - Show: Text overlay: 'Model A space != Model B space'.
- **Point 2:** "Use the same model, version, prefixes and metric for queries and documents."
  - Show: Text overlay: the four things that must match.
- **Point 3:** "Migrate with a new index and an eval set, never by mixing."
  - Show: Text overlay: 'New index, test, then switch'.
- **Example:** "Store the model name with each vector and assert it matches on search."
  - Show: Code block from Example, highlighting the assert line.
- **Takeaway:** "Query and document vectors must come from the same model, or search fails silently."
  - Show: Face-to-camera with the Remember line as a text overlay.
