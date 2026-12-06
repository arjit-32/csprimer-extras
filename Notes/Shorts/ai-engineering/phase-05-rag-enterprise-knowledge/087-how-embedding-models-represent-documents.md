# How Embedding Models Represent Documents

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#87)
- **Why it matters:** Embeddings are what let you search by meaning instead of exact words.

## Overview
Keyword search misses "time off" when the document says "annual leave". Embeddings turn text into numbers so similar meanings end up close together, letting computers compare meaning rather than spelling.

## How It Works
- Text is tokenized and passed through a trained neural network.
- The network outputs one fixed-length vector for the whole text.
- Closeness is measured with cosine similarity, the angle between vectors: 1 means same direction, 0 unrelated, negative opposite.
- Cosine = (a . b) / (|a| x |b|): the dot product divided by the two lengths, so only direction matters.
- Search embeds the question and finds the nearest chunk vectors.

## Example
Cosine similarity with 2-number vectors (real ones have hundreds):

```python
import math
def cos(a, b):
    dot = sum(x*y for x, y in zip(a, b))
    return dot / (math.hypot(*a) * math.hypot(*b))

print(round(cos([1, 0], [1, 1]), 2))   # 0.71
print(round(cos([1, 0], [0, 1]), 2))   # 0.0
```

The first pair points in similar directions (0.71); the second is perpendicular, so unrelated (0.0).

## Watch Out
- Embedding every chunk costs money or compute at ingestion; query embedding adds a little latency.
- Dimension size affects storage and speed.
- Models have a maximum input length; longer text is truncated or must be chunked.
- Embeddings can be weak on exact IDs, codes and rare names, and high similarity means related, not correct.

## Remember
Embeddings place similar meanings near each other, so search becomes finding nearest neighbours.

## Script Overview
- **Hook:** "Search for 'time off' and miss the document that says 'annual leave'."
  - Show: Face-to-camera, then a search box with zero results.
- **Point 1:** "An embedding model turns text into a fixed-length vector of numbers."
  - Show: Text overlay: 'text -> [0.12, -0.8, ...]'.
- **Point 2:** "Cosine similarity compares direction: 1 means same direction, 0 unrelated."
  - Show: Text overlay: the cosine formula.
- **Point 3:** "Search embeds the question and finds the nearest vectors."
  - Show: Text overlay: 'Nearest neighbours = relevant chunks'.
- **Example:** "Two tiny vectors score 0.71 when similar and 0.0 when perpendicular."
  - Show: Code block from Example with both printed results.
- **Takeaway:** "Embeddings place similar meanings near each other, so search becomes finding nearest neighbours."
  - Show: Face-to-camera with the Remember line as a text overlay.
