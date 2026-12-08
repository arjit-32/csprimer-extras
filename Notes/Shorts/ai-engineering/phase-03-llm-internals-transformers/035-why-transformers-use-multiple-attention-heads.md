# Why Transformers Use Multiple Attention Heads

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#35)
- **Why it matters:** Multi-head attention is how one transformer layer tracks several kinds of relationships at once, and it appears in every model spec.

## Overview
One attention pass gives one set of weights per token, but a token may need several kinds of context at once: the subject, the nearest verb, a referenced name. Multi-head attention runs several smaller attentions in parallel and combines them.

## Diagram
```text
vector (d_model = 8)
   +--> head 1 [4 dims]: own W_Q, W_K, W_V --> attention --+
   +--> head 2 [4 dims]: own W_Q, W_K, W_V --> attention --+
                                         concatenate (back to 8)
                                         x W_O (mix the heads)
```
*Each head attends separately; a final matrix mixes their outputs.*

## How It Works
- Split: d_head = d_model / heads. The original paper used 512 and 8 heads, so 64 per head.
- Each head has its own learned Q, K, V projections and runs normal attention.
- Concatenate the head outputs, then mix with a learned matrix W_O.
- Compute is about the same as one big head, since each head is smaller.

## Example
```python
d_model, heads = 8, 2
x, d = list(range(d_model)), d_model // heads
print([x[i * d:(i + 1) * d] for i in range(heads)])  # [[0,1,2,3],[4,5,6,7]]
```
Each head gets its own slice. Real heads also have their own projections.

## Watch Out
- Heads are not neatly assigned jobs; some learn clear patterns, many are redundant. Do not claim "this head does grammar".
- Variants like grouped-query attention share keys and values across heads to shrink the KV cache.

## Key Takeaways
- Multiple heads let a layer look at the text in several ways at once.
- Outputs are concatenated and mixed.
- More heads is not always better.

## Remember
Multiple heads let one layer look at the same text several ways, at about the cost of one.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [DataCamp: multi-head attention in transformers (tutorial with diagrams)](https://www.datacamp.com/tutorial/multi-head-attention-transformers) · credit: DataCamp
