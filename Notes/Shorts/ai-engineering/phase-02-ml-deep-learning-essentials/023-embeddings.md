# Embeddings: The Bridge Between ML and LLM Apps

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#23)
- **Why it matters:** Embeddings let you search and compare text by meaning, and they power retrieval in enterprise AI assistants.

## Overview
Keyword matching misses synonyms like "vacation" and "annual leave". Embeddings convert text into lists of numbers so similar meanings land close together, like coordinates on a map with hundreds or thousands of dimensions.

## Diagram
```text
        meaning space (2-D toy)
 y ^
   |  cat *  * dog          close = similar meaning
   |
   |                    * invoice          far = unrelated
   +-------------------------------> x
 text --> embedding model --> [0.1, 0.9, ...] (fixed-length vector)
```
*Real embeddings have hundreds or thousands of dimensions, not two.*

## How It Works
- An embedding model takes text and outputs a fixed-length vector, trained so related meanings land nearby.
- The individual numbers aren't readable; meaning is in relative positions.
- Embed documents once and store the vectors; embed each query at question time.
- Closeness is measured with a similarity score such as cosine similarity.

## Example
Hand-made 2-D vectors (cosine similarity as the closeness score):
```python
emb = {"cat": [0.1, 0.9], "dog": [0.2, 0.8], "invoice": [0.9, 0.1]}
# cos(cat, dog)     = 0.99  -> close
# cos(cat, invoice) = 0.22  -> far
```
- Cat and dog are close; cat and invoice are not.

## Watch Out
- Queries and documents must use the same embedding model; changing it means re-embedding everything stored.
- Embeddings capture rough meaning, not exact facts, so keyword search still matters.

## Key Takeaways
- An embedding is a vector that encodes meaning.
- Nearby vectors mean similar text.
- One embedding model for both documents and queries.

## Remember
An embedding is a vector of meaning, and nearby vectors mean similar text.
