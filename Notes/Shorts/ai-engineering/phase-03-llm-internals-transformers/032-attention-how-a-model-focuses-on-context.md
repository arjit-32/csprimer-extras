# Attention: How a Model Focuses on Context

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#32)
- **Why it matters:** Attention is the core mechanism of every modern LLM: it lets each token decide which other tokens matter right now.

## Overview
Understanding a word often depends on a distant one, as with "it" in "The trophy didn't fit in the suitcase because it was too big". Attention lets each token score how relevant every other token is and blend their information accordingly, instead of squeezing everything into a limited memory.

## Diagram
```text
  "The trophy didn't fit in the suitcase because it was too big"
                                                     ^
                                         current token: "it"

  1. Score "it" against the other tokens (softmax, weights sum to 1):
       trophy 0.66   suitcase 0.24   others 0.10
  2. Blend the Value vectors with those weights:
       output = 0.66*V(trophy) + 0.24*V(suitcase) + ...
  3. Result: "it" now carries mostly "trophy" information
```
*Illustrative weights: the current token takes a relevance-weighted blend of the others.*

## How It Works
- **Score:** compute how relevant each token is to the current one (a number per token).
- **Normalize:** softmax turns the scores into weights that add up to 1.
- **Blend:** multiply each token's value by its weight and add them up (a weighted average).
- **Result:** a new vector for the current token, enriched with context, computed for all tokens in parallel.
- How the scores are produced (query, key, value) is covered in the next Short.

## Example
```python
import math

scores = [2.0, 1.0, 0.1]      # relevance of three tokens
values = [10, 20, 30]         # info carried by each token
exps = [math.exp(s) for s in scores]
w = [e / sum(exps) for e in exps]
print([round(x, 2) for x in w], round(sum(a * b for a, b in zip(w, values)), 2))
# [0.66, 0.24, 0.1] 14.4
```
Softmax turns made-up scores into weights of 66%, 24% and 10%. The result, 14.4, sits closest to the most relevant token's value.

## Watch Out
- Attention cost grows with the square of sequence length, a big reason long contexts are expensive and slow.
- Optimised attention implementations and caching are what make long contexts practical.
- Attention weights are not a reliable explanation of why a model answered as it did; do not over-interpret them.
- Common mistake: thinking attention means the model "understands" like a person. It is a weighted mixing operation.

## Remember
Attention is a soft lookup: each token takes a relevance-weighted blend of all the others.

## Script Overview
- **Hook:** "How does the word "it" know it means the trophy, not the suitcase?"
  - Show: the trophy sentence as text overlay with "it" circled.
- **Point 1:** "Each token scores every other token for relevance to itself."
  - Show: the Diagram, pointing at the score row.
- **Point 2:** "Softmax turns scores into weights, and the output is a weighted blend of values."
  - Show: the Diagram's lower half with the weighted sum.
- **Point 3:** "It runs for every token at once, but cost grows with the square of length."
  - Show: text overlay: n tokens, n x n scores.
- **Example:** "Scores 2, 1 and 0.1 become 66%, 24% and 10%, giving 14.4."
  - Show: the code block run in a terminal showing the weights.
- **Takeaway:** "Attention is a soft lookup: each token takes a relevance-weighted blend of the others."
  - Show: face-to-camera with the Remember line overlaid.
