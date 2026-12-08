# Top-k vs Top-p Sampling

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#41)
- **Why it matters:** Top-k and top-p cut off the unlikely tail of the distribution, so you keep variety without the model drifting into nonsense.

## Overview
A vocabulary of tens of thousands of tokens has a long tail of unlikely tokens that can add up and derail an answer. Top-k and top-p truncate that tail before sampling.

## Diagram
```text
the 0.50 | a 0.30 | an 0.10 | this 0.06 | that 0.04
running total: 0.50, 0.80, 0.90

top-k = 2    : keep the, a         (fixed count)
top-p = 0.85 : keep the, a, an     (stop once total >= 0.85)
then renormalise and sample
```
*Same distribution, cut by count or by cumulative probability.*

## How It Works
- Sort tokens by probability, high to low.
- Top-k keeps a fixed number of tokens, whatever the distribution looks like.
- Top-p (nucleus) adds tokens until the running total reaches p. The shortlist grows when the model is unsure and shrinks when it is confident.
- Renormalise to sum to 1, then sample. Often combined with temperature; providers differ in which they expose.

## Example
```python
probs = [("the", .5), ("a", .3), ("an", .1), ("this", .06), ("that", .04)]
top_k = [w for w, _ in probs[:2]]
top_p, total = [], 0
for w, p in probs:
    top_p.append(w); total += p
    if total >= 0.85: break
print(top_k, top_p)   # ['the', 'a'] ['the', 'a', 'an']
```

## Watch Out
- Change one knob at a time. Changing temperature, top-k and top-p together hides what helped.
- For extraction or code, low temperature is usually enough; truncation matters most for creative text.

## Key Takeaways
- Top-k keeps a fixed number of candidates.
- Top-p keeps a fixed amount of probability.
- Top-p adapts to model confidence, so it is a popular default.

## Remember
Top-k keeps a fixed number of candidates, top-p keeps a fixed amount of probability.
