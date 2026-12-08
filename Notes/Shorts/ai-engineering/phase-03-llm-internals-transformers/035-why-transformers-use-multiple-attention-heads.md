# Why Transformers Use Multiple Attention Heads

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#35)
- **Why it matters:** Multi-head attention is how one transformer layer tracks several kinds of relationships at once, and it appears in every model spec.

## Overview
One attention pass gives a single set of weights per token, but a token may need several kinds of context at once, such as the subject, the nearest verb or a referenced name. Multi-head attention runs several smaller attentions in parallel, each with its own projections, and combines them.

## Diagram
```text
vector (d_model = 8)
   |
   +--> split into heads
          head 1 [4 dims]: own W_Q, W_K, W_V --> attention --+
          head 2 [4 dims]: own W_Q, W_K, W_V --> attention --+
                                                             |
                                          concatenate (back to 8)
                                                             |
                                          x W_O (mix the heads)
                                                             v
                                                          output
```
*Each head attends separately; a final matrix mixes their outputs.*

## How It Works
- **Split:** d_model is divided among h heads, so d_head = d_model / h. The original paper used d_model = 512 with 8 heads, giving 64 per head.
- **Each head:** applies its own learned W_Q, W_K, W_V and runs normal attention.
- **Concatenate:** join all head outputs back to d_model size.
- **Mix:** a final learned matrix W_O blends the heads together.
- **Cost:** about the same compute as one big head, since each head is smaller.
- **Caveat:** heads are not neatly assigned jobs; some learn interpretable patterns, many are redundant.

## Example
```python
d_model, heads = 8, 2
x = list(range(d_model))
d_head = d_model // heads
print([x[i * d_head:(i + 1) * d_head] for i in range(heads)])
# [[0, 1, 2, 3], [4, 5, 6, 7]]
```
Each head gets its own slice of 4 numbers. In a real model each head also has its own learned projections, then outputs are concatenated and mixed.

## Watch Out
- Number of heads and layers appear in model specs; they affect size and memory but you rarely tune them.
- Variants such as grouped-query attention share keys and values across heads to cut KV cache memory and speed inference; some modern models use it.
- Do not claim a specific head "does grammar"; research shows mixed, partly redundant roles.
- Common mistake: assuming more heads is always better. Gains flatten and cost grows.

## Remember
Multiple heads let one layer look at the same text in several ways at once, without costing much more than one.

## Script Overview
- **Hook:** "Why does a transformer run attention many times in parallel?"
  - Show: face-to-camera, then the Diagram appearing.
- **Point 1:** "One attention pass averages together every kind of context a token needs."
  - Show: text overlay: subject, verb, referenced name.
- **Point 2:** "Split the vector into heads, each with its own Q, K, V and weights."
  - Show: the Diagram's two head rows.
- **Point 3:** "Concatenate the outputs and mix them with a learned matrix."
  - Show: the Diagram's concatenate and W_O steps.
- **Example:** "A vector of 8 numbers splits into two heads of 4."
  - Show: the code block and its printed slices.
- **Takeaway:** "Many heads let one layer see the text in several ways at once."
  - Show: face-to-camera with the Remember line overlaid.
