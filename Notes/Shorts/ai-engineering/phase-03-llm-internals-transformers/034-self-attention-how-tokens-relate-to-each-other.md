# Self-Attention: How Tokens Relate to Each Other

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#34)
- **Why it matters:** Self-attention is the operation that lets every token in your prompt gather context from every other token, and it is the heart of the transformer.

## Overview
Meaning depends on neighbours: "bank" near "river" differs from "bank" near "loan", and a fixed vector per word cannot capture that. Self-attention makes each token's vector depend on the surrounding tokens, with queries, keys and values all coming from the same sequence.

## Diagram
```text
tokens:   The    bank   of     the    river
          q1     q2     q3     q4     q5     (each query vs all keys)

          k1 k2 k3 k4 k5
   q1     .  x  x  x  x      n x n score table
   q2     .  .  x  x  x      row i = how token i attends
   q3     .  .  .  x  x      to every token
   ...                       softmax each row, mix values

   x = blocked by the causal mask in decoder models
```
*Self-attention builds an n by n score table; decoders mask the upper triangle.*

## How It Works
- Start with one vector per token (embedding plus position) and compute Q, K, V for each.
- **Score matrix:** every query against every key gives an n by n table for n tokens. Row i shows how much token i attends to each token.
- Softmax each row so weights sum to 1; each token's output is the weighted sum of all value vectors.
- **Causal mask (decoder models):** a token may attend only to itself and earlier tokens, so future scores are blocked. This stops the model cheating when predicting the next token.
- Models stack many layers to build up meaning; one pass does not capture everything.

## Example
```python
import math

x = [[1, 0], [0, 1], [1, 1]]   # three token vectors

def softmax(r):
    e = [math.exp(v) for v in r]
    return [round(v / sum(e), 2) for v in e]

for q in x:
    print(softmax([sum(a * b for a, b in zip(q, k)) / math.sqrt(2) for k in x]))
# [0.4, 0.2, 0.4] / [0.2, 0.4, 0.4] / [0.25, 0.25, 0.5]
```
Each row is one token's attention over all three. For brevity Q, K and V all equal the input, which real models do not do.

## Watch Out
- Compute and memory grow with the square of sequence length, so long prompts are slower and pricier.
- The causal mask is why decoder LLMs generate left to right and cannot see future tokens.
- Details in a very long prompt may be attended to less reliably, so put key instructions clearly.
- Common mistake: thinking one pass of attention captures all relationships.

## Remember
Self-attention lets every token gather context from every other token, so the same word gets different vectors in different sentences.

## Script Overview
- **Hook:** ""Bank" means something different next to "river" than next to "loan"."
  - Show: two short phrases as text overlay with "bank" highlighted.
- **Point 1:** "In self-attention, queries, keys and values all come from the same tokens."
  - Show: the Diagram's token row at the top.
- **Point 2:** "Every query scores every key, giving an n by n table of weights."
  - Show: the Diagram's score table, tracing one row.
- **Point 3:** "In decoder models a causal mask blocks future tokens."
  - Show: the Diagram's x marks in the upper triangle.
- **Example:** "A three-token table where the third token gives itself the largest weight, 0.5."
  - Show: the code block and the three printed rows.
- **Takeaway:** "Self-attention makes each token's meaning depend on its context."
  - Show: face-to-camera with the Remember line overlaid.
