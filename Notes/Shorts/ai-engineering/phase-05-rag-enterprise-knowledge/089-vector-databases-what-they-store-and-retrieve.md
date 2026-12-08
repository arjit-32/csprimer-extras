# Vector Databases: What They Store and Retrieve

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#89)
- **Why it matters:** A vector database makes finding the nearest vectors fast across millions of chunks.

## Overview
Comparing a question vector to every stored vector is fine for hundreds of chunks but too slow for millions. A vector database stores vectors with metadata and uses special indexes to find close neighbours quickly.

## How It Works
- Each record holds an ID, the vector, the chunk text (or a pointer to it) and metadata.
- An index such as graph-based HNSW organises vectors for fast search.
- Search is usually approximate nearest neighbour (ANN): much faster, very slightly less than perfect recall.
- You send a query vector and k, and get the k most similar records with scores.

## Example
The brute-force version a vector DB replaces:

```python
def top_k(query, records, k=2):
    scored = [(cos(query, r["vec"]), r["text"]) for r in records]
    return sorted(scored, reverse=True)[:k]
```
This scans every record: exact, but time grows linearly with data.

## Watch Out
- Indexes can use a lot of RAM, and update and delete support differs by product, so check before choosing.
- For about 10,000 chunks a dedicated vector DB is often overkill; an in-process index or an extension to your existing database may do.

## Key Takeaways
- A vector DB stores vectors plus metadata and searches by similarity.
- ANN trades a little accuracy for big speed.
- Match the tool to your scale.

## Remember
A vector database trades a tiny bit of accuracy for fast nearest-neighbour search at scale.
