# How Embedding Models Represent Documents

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#87)
- **Why it matters:** Embeddings are what let you search by meaning instead of exact words.

## Overview
Keyword search misses "time off" when the document says "annual leave". An embedding model turns text into a vector so similar meanings land close together.

## How It Works
- A trained neural network turns a piece of text into one fixed-length vector.
- Closeness is usually cosine similarity: the dot product divided by the two lengths, so only direction matters.
- 1 means same direction, 0 unrelated, negative opposite (text embeddings rarely go far below 0).
- Search embeds the question and finds the nearest chunk vectors.

## Example
Two-number vectors; real ones have hundreds or thousands:

```python
def cos(a, b):
    dot = sum(x*y for x, y in zip(a, b))
    return dot / (math.hypot(*a) * math.hypot(*b))
print(round(cos([1, 0], [1, 1]), 2))   # 0.71  similar direction
print(round(cos([1, 0], [0, 1]), 2))   # 0.0   unrelated
```

## Watch Out
- Embeddings can be weak on exact IDs, codes and rare names, and high similarity means related, not correct.
- Models have a maximum input length, so long text must be chunked.

## Key Takeaways
- Embeddings turn meaning into position in a vector space.
- Search becomes finding nearest neighbours.
- Great for paraphrase, weak for exact codes.

## Remember
Embeddings place similar meanings near each other, so search becomes finding nearest neighbours.
