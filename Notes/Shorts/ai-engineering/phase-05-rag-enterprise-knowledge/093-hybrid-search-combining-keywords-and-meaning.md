# Hybrid Search: Combining Keywords and Meaning

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#93)
- **Why it matters:** Combining lexical and semantic search covers both exact terms and paraphrased questions.

## Overview
Keyword and vector search each miss things the other finds, so running both and merging improves recall. The problem is that their scores are on different scales, so you cannot just add them.

## Diagram
```text
 query
   +--------------------+--------------------+
   v                                         v
 +-----------------+                +-----------------+
 | keyword (BM25)  |                | vector search   |
 | ranked IDs      |                | ranked IDs      |
 +--------+--------+                +--------+--------+
          |                                  |
          +----------------+-----------------+
                           v
                +----------------------+
                | RRF: sum 1/(k+rank)  |
                +----------+-----------+
                           v
                    merged top results
```
*Both searches run on the same query; fusion merges the two ranked lists.*

## How It Works
- Run keyword search (for example BM25) and vector search for the same query.
- Each returns a ranked list of chunk IDs.
- Reciprocal Rank Fusion (RRF) scores each result 1 / (k + rank) per list and sums the scores.
- k is a small constant (60 is a common default) that softens the advantage of rank 1.
- Sort by combined score. Alternative: weighted blending after normalising scores.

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
A is 1st and 2nd, so 1/61 + 1/62 beats B's 1/61 alone. D and E tie at 1/63; Python's sort keeps their original order.

## Watch Out
- Two searches mean two backends (or one supporting both); run them in parallel for latency.
- RRF needs no score normalisation, which makes it easy and robust.
- Retrieve more candidates than needed (like 20-50), then rerank (#94).
- Verify hybrid beats each method alone on your queries; it usually helps.
- Common mistake: adding raw BM25 and cosine scores directly.

## Remember
Merge by rank, not by raw score; a result both methods like deserves more trust.

## Script Overview
- **Hook:** "Keyword search misses synonyms and vector search misses exact codes. What if you run both?"
  - Show: Face to camera, then the Diagram's two parallel boxes.
- **Point 1:** "Hybrid search runs both on one query and gets two ranked lists."
  - Show: The Diagram, tracing both arrows from the query.
- **Point 2:** "Their scores are on different scales, so you cannot just add them."
  - Show: Text overlay: BM25 score vs cosine score, with a crossed-out plus.
- **Point 3:** "Reciprocal Rank Fusion gives each result 1 over 60 plus rank, per list, and sums."
  - Show: The RRF box in the Diagram, then the formula as text.
- **Example:** "Document A is first and second in the two lists, so it rises to the top."
  - Show: The Python rrf code block and its printed output.
- **Takeaway:** "Merge by rank, not by raw score; a result both methods like deserves more trust."
  - Show: Face to camera with the line as a text overlay.
