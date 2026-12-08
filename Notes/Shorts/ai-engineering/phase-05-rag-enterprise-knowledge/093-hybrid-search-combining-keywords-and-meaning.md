# Hybrid Search: Combining Keywords and Meaning

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#93)
- **Why it matters:** Combining lexical and semantic search covers both exact terms and paraphrased questions.

## Overview
Keyword and vector search each miss things the other finds, so run both and merge. Their scores are on different scales, so you cannot just add them; merge by rank instead.

## Diagram
```text
 query --> keyword (BM25) --> ranked IDs --+
   |                                       +--> RRF: sum 1/(k+rank) --> merged top results
   +-----> vector search  --> ranked IDs --+
```
*Both searches run on the same query; fusion merges the two ranked lists.*

## How It Works
- Run BM25 and vector search for the same query; each returns a ranked list.
- Reciprocal Rank Fusion (RRF) gives each result 1 / (k + rank) per list and sums them.
- k is a small constant (60 is a common default) that softens the advantage of rank 1.
- Sort by the combined score. No score normalisation needed.

## Example
```python
def rrf(lists, k=60):
    s = {}
    for lst in lists:
        for rank, doc in enumerate(lst, start=1):
            s[doc] = s.get(doc, 0) + 1 / (k + rank)
    return sorted(s, key=s.get, reverse=True)
print(rrf([["A","C","D"], ["B","A","E"]]))   # ['A', 'B', 'C', 'D', 'E']
```
A is in both lists (1/61 + 1/62), so it beats B's 1/61 alone.

## Watch Out
- Never add raw BM25 and cosine scores directly.
- Retrieve more candidates than you need (20-50), then rerank, and check hybrid beats each method alone on your queries.

## Key Takeaways
- Hybrid search covers exact terms and meaning.
- Merge by rank with RRF, not by raw score.
- A result both methods like deserves more trust.

## Remember
Merge by rank, not by raw score; a result both methods like deserves more trust.

## Visuals to Pull Up
- [Hybrid RAG pipeline diagram: keyword and vector searches produce two ranked lists that are fused](https://www.mongodb.com/resources/basics/reciprocal-rank-fusion) · credit: MongoDB
- [Why RRF merges by rank instead of adding raw BM25 and vector scores](https://redis.io/blog/reciprocal-rank-fusion/) · credit: Redis
