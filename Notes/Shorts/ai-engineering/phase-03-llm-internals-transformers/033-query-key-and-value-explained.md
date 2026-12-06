# Query, Key and Value Explained Visually

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#33)
- **Why it matters:** Q, K and V are the three vectors that make attention work, and they show up in every transformer diagram and paper.

## Overview
Attention needs a way to decide which tokens are relevant and the information to pass along. Query, key and value separate those roles, so a token can ask for what it needs (query), advertise what it has (key), and hand over information (value) independently.

## Diagram
```text
token vector x
   |-- x W_Q --> Query  "what am I looking for?"
   |-- x W_K --> Key    "what do I offer?"
   `-- x W_V --> Value  "what do I hand over?"

   Query . Keys          --> scores
   scores / sqrt(d_k)    --> scaled
   softmax               --> weights (sum to 1)
   weights x Values      --> output vector
```
*Q, K and V are three learned projections of the same token vector.*

## How It Works
- **Projection:** Q = x W_Q, K = x W_K, V = x W_V. Here x is the token vector and the W matrices are learned.
- **Match:** dot product of a query with each key. It multiplies matching positions and sums them, so similar vectors give big numbers.
- **Scale:** divide by sqrt(d_k), the key vector size, so numbers do not get too large for softmax.
- **Softmax and blend:** turn matches into weights, then take the weighted sum of the values.
- **Formula:** Attention(Q, K, V) = softmax(Q K^T / sqrt(d_k)) V.

## Example
```python
q = [1, 0]
keys = {"Alice": [1, 0], "Paris": [0, 1], "leave": [1, 1]}
scores = {k: sum(a * b for a, b in zip(q, v)) for k, v in keys.items()}
print(scores)
# {'Alice': 1, 'Paris': 0, 'leave': 1}
```
The query points the same way as "Alice" and "leave" (score 1) and is unrelated to "Paris" (score 0). Scaling, softmax and blending the values come next (not shown).

## Watch Out
- You will not implement Q, K, V yourself, but the terms explain KV caching, a key inference optimisation.
- Inference servers store K and V for earlier tokens so they are not recomputed; this cache uses GPU memory and grows with context length.
- Common mistake: thinking Q, K, V are three different inputs. In self-attention they are three learned projections of the same token vectors.
- The library analogy is an intuition, not literal; the model learns whatever projections work.

## Remember
Query asks, key advertises, value delivers: match queries to keys, then blend the values.

## Script Overview
- **Hook:** "Every transformer diagram has Q, K and V, so what are they?"
  - Show: a transformer paper figure screenshot or the Diagram's top three lines.
- **Point 1:** "Query is what a token looks for, key is what it offers, value is what it passes on."
  - Show: the Diagram's top half, labelling each projection.
- **Point 2:** "Match each query against every key with a dot product, then softmax into weights."
  - Show: the Diagram's lower half, highlighting scores and softmax.
- **Point 3:** "Blend the values with those weights; stored K and V are the KV cache that eats memory."
  - Show: text overlay: KV cache grows with context.
- **Example:** "A query [1, 0] scores 1 against Alice and leave, and 0 against Paris."
  - Show: the code block and its printed scores.
- **Takeaway:** "Query asks, key advertises, value delivers."
  - Show: face-to-camera with the Remember line overlaid.
