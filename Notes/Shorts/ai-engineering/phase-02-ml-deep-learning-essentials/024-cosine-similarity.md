# Cosine Similarity: Comparing Meaning with Math

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#24)
- **Why it matters:** Cosine similarity is the standard way to score how close two embeddings are, which decides what retrieval returns.

## Overview
After embedding text we need one number saying how similar two vectors are. Plain distance depends on vector length, but we mostly care about the direction they point, which reflects meaning. Cosine similarity measures the angle between two arrows, ignoring their length.

## How It Works
- Dot product: multiply matching positions and add them up.
- Length (norm): square each number, add, take the square root.
- Cosine similarity = dot(a, b) / (length(a) x length(b)).
- It ranges from -1 to 1: same direction 1, perpendicular 0, opposite -1.
- Dividing by lengths removes magnitude; if vectors are normalized to length 1, cosine equals the dot product.

## Example
For a = [1, 2] and b = [2, 1]: dot = 4, both lengths are the square root of 5, so 4 / 5 = 0.8.
```python
import math

def cosine(a, b):
    dot = sum(x * y for x, y in zip(a, b))
    return dot / (math.hypot(*a) * math.hypot(*b))

print(round(cosine([1, 2], [2, 1]), 2), round(cosine([1, 2], [2, 4]), 2))
```
Output: `0.8 1.0`. The second pair points the same way (one is just longer), so the score is 1.

## Watch Out
- A "high" score is relative; thresholds differ between models, so calibrate on your own data.
- Common mistake: treating 0.8 as a universal "good match" cutoff.
- Common mistake: comparing scores across different embedding models.
- Vector databases use approximate search to stay fast across millions of vectors; check which similarity measure your model and database expect.

## Remember
Cosine similarity compares direction, not size, and its scores only mean something within one model.

## Script Overview
- **Hook:** "How does AI decide two sentences mean the same thing?"
  - Show: Face-to-camera, then two sentences side by side.
- **Point 1:** "Cosine similarity measures the angle between two vectors."
  - Show: Hand-drawn two arrows with an angle between them.
- **Point 2:** "1 means same direction, 0 unrelated, minus 1 opposite; length is ignored."
  - Show: Text overlay: 1, 0, -1 on a number line.
- **Point 3:** "Scores are only comparable within the same embedding model."
  - Show: Text overlay: no universal 0.8 cutoff.
- **Example:** "[1,2] versus [2,1] scores 0.8; [1,2] versus [2,4] scores 1."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "Compare direction, not size, and calibrate thresholds yourself."
  - Show: Face-to-camera, Remember line as a text overlay.
