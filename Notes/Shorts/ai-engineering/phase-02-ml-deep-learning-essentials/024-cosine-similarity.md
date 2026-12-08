# Cosine Similarity: Comparing Meaning with Math

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#24)
- **Why it matters:** Cosine similarity is the standard way to score how close two embeddings are, which decides what retrieval returns.

## Overview
After embedding text we need one number saying how similar two vectors are. We mostly care about the direction they point, which reflects meaning, not their length. Cosine similarity measures the angle between two arrows.

## How It Works
- Dot product: multiply matching positions and add them up.
- Length: square each number, add, take the square root.
- Cosine similarity = dot(a, b) / (length(a) x length(b)).
- It ranges from -1 to 1: same direction 1, perpendicular 0, opposite -1. For length-1 vectors it equals the dot product.

## Example
For a = [1, 2] and b = [2, 1]: dot = 4, both lengths are the square root of 5, so 4 / 5 = 0.8.
```python
def cosine(a, b):
    dot = sum(x * y for x, y in zip(a, b))
    return dot / (math.hypot(*a) * math.hypot(*b))

print(round(cosine([1, 2], [2, 1]), 2), round(cosine([1, 2], [2, 4]), 2))  # 0.8 1.0
```
- The second pair points the same way (one is just longer), so it scores 1.

## Watch Out
- A "high" score is relative; thresholds differ between models, so calibrate on your own data and never treat 0.8 as universally good.
- Scores from different embedding models can't be compared; check which similarity measure your model and vector database expect.

## Key Takeaways
- Cosine similarity compares direction, not size.
- Scores run from -1 to 1.
- Scores only mean something within one model.

## Remember
Cosine similarity compares direction, not size, and its scores only mean something within one model.
