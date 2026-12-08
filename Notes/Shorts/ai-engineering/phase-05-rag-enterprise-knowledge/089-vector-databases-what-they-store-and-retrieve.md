# Vector Databases: What They Store and Retrieve

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#89)
- **Why it matters:** A vector database makes finding the nearest vectors fast across millions of chunks.

## Overview
Comparing a question vector to every stored vector works for hundreds of chunks but is far too slow for millions. A vector database stores vectors with metadata and uses special indexes to find close neighbours quickly.

## How It Works
- Each record holds an ID, the vector, the chunk text or a pointer to it, and metadata.
- An index structure (for example graph-based HNSW, or clustering-based) organises vectors for fast search.
- Search is usually approximate nearest neighbour (ANN): very fast, very slightly less than perfect recall.
- You send a query vector and k; you get the k most similar records with scores.
- Metadata filters can narrow candidates (#91).

## Example
The brute-force version a vector DB replaces:

```python
def top_k(query, records, k=2):
    scored = [(cos(query, r["vec"]), r["text"]) for r in records]
    return sorted(scored, reverse=True)[:k]
```

This scans every record: exact results, but time grows linearly with data. A vector DB gives nearly the same answer without scanning everything.

## Watch Out
- Options include dedicated vector DBs and vector extensions in databases you already run; choose by scale, ops effort and filtering needs.
- Tune recall versus latency versus memory; indexes can use a lot of RAM.
- Update and delete support differs across products; check before choosing.
- A vector DB for 10,000 chunks is often overkill; a simple in-process index may do.

## Remember
A vector database trades a tiny bit of accuracy for fast nearest-neighbour search at scale.

## Script Overview
- **Hook:** "Scanning every vector for every question works for hundreds, not millions."
  - Show: Face-to-camera, then a loop counter spinning up to a million.
- **Point 1:** "A vector database stores ID, vector, text and metadata for each chunk."
  - Show: Text overlay: the four fields as a record.
- **Point 2:** "An ANN index like HNSW finds close neighbours fast, with slightly imperfect recall."
  - Show: Text overlay: 'Fast, approximate'.
- **Point 3:** "Check scale, RAM, filtering, and update and delete support before choosing."
  - Show: Text overlay: the four checks as a list.
- **Example:** "The brute-force top-k loop that a vector database replaces."
  - Show: Code block from Example, highlighting the scan over every record.
- **Takeaway:** "A vector database trades a tiny bit of accuracy for fast nearest-neighbour search at scale."
  - Show: Face-to-camera with the Remember line as a text overlay.
