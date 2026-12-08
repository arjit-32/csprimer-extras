# Query, Key and Value Explained Visually

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#33)
- **Why it matters:** Q, K and V are the three vectors that make attention work, and they show up in every transformer diagram and paper.

## Overview
Query, key and value separate the roles in attention: a token asks for what it needs (query), advertises what it has (key), and hands over information (value). All three are learned projections of the same token vector.

## Diagram
```text
token vector x
   |-- x W_Q --> Query  "what am I looking for?"
   |-- x W_K --> Key    "what do I offer?"
   `-- x W_V --> Value  "what do I hand over?"

softmax(Q K^T / sqrt(d_k)) V  --> output vector
```
*Q, K and V are three learned projections of one vector.*

## How It Works
- Project: Q = x W_Q, K = x W_K, V = x W_V, with learned matrices W.
- Match: dot product of a query with each key; similar vectors give big scores.
- Scale by sqrt(d_k) (key vector size) so softmax does not saturate.
- Softmax into weights, then take the weighted sum of the values.

## Example
```python
q = [1, 0]
keys = {"Alice": [1, 0], "Paris": [0, 1], "leave": [1, 1]}
print({k: sum(a * b for a, b in zip(q, v)) for k, v in keys.items()})
# {'Alice': 1, 'Paris': 0, 'leave': 1}
```
The query matches "Alice" and "leave" and ignores "Paris". Scaling, softmax and blending values would follow.

## Watch Out
- Inference servers cache K and V of earlier tokens (the KV cache) so they are not recomputed. It uses GPU memory and grows with context length.
- The library analogy is intuition only; the model learns whatever projections work.

## Key Takeaways
- Query asks, key advertises, value delivers.
- Q, K and V come from the same token vectors, not three inputs.
- K and V are what the KV cache stores.

## Remember
Query asks, key advertises, value delivers: match queries to keys, then blend the values.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Towards Data Science: Illustrated self-attention (step-by-step Q, K, V)](https://towardsdatascience.com/illustrated-self-attention-2d627e33b20a) · credit: Raimi Karim, Towards Data Science
- [Sebastian Raschka: self-attention from scratch](https://sebastianraschka.com/blog/2023/self-attention-from-scratch.html) · credit: Sebastian Raschka
