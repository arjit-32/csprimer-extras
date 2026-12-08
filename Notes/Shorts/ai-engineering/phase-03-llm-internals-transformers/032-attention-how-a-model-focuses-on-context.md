# Attention: How a Model Focuses on Context

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#32)
- **Why it matters:** Attention is the core mechanism of every modern LLM: it lets each token decide which other tokens matter right now.

## Overview
In "The trophy didn't fit in the suitcase because it was too big", what does "it" mean? Attention lets each token score how relevant every other token is, then blend their information by those scores.

## Diagram
```text
"... trophy ... suitcase ... because it was too big"
current token: "it"

1. score "it" vs other tokens, softmax: trophy 0.66 | suitcase 0.24 | rest 0.10
2. output = 0.66*V(trophy) + 0.24*V(suitcase) + ...
3. "it" now carries mostly "trophy" information
```
*Illustrative weights: each token takes a relevance-weighted blend of the others.*

## How It Works
- Score: how relevant is each token to the current one.
- Normalise: softmax turns scores into weights that sum to 1.
- Blend: weighted sum of the tokens' value vectors.
- Done for all tokens in parallel. Where the scores come from (query, key, value) is the next short.

## Example
```python
import math
scores, values = [2.0, 1.0, 0.1], [10, 20, 30]
e = [math.exp(s) for s in scores]
w = [x / sum(e) for x in e]
print(round(sum(a * b for a, b in zip(w, values)), 2))   # 14.4
```
Weights are 66%, 24% and 10%, so the result sits closest to the most relevant token's value.

## Watch Out
- Cost grows with the square of sequence length, a big reason long contexts are slow and expensive.
- Attention weights are not a reliable explanation of an answer, and attention is a weighted mix, not human understanding.

## Key Takeaways
- Attention is a soft lookup over the other tokens.
- Softmax weights decide how much each token contributes.
- It is quadratic in length, so long prompts cost more.

## Remember
Attention is a soft lookup: each token takes a relevance-weighted blend of all the others.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Deepgram: visualizing and explaining transformer models from the ground up](https://deepgram.com/blog/visualizing-and-explaining-transformer-models-from-the-ground-up) · credit: Deepgram
- [Transformer Explainer paper (interactive Georgia Tech tool)](https://huggingface.co/papers/2408.04619) · credit: Georgia Tech Polo Club / Hugging Face Papers
