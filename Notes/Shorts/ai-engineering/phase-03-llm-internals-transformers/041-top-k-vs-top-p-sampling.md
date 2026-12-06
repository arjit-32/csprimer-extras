# Top-k vs Top-p Sampling

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#41)
- **Why it matters:** Top-k and top-p cut off the unlikely tail of the distribution, so you can keep variety without the model drifting into nonsense.

## Overview
Even with a sensible temperature, a vocabulary of tens of thousands of tokens has a long tail of unlikely tokens that can add up, get picked now and then, and derail an answer. Top-k and top-p truncate that tail before sampling.

## Diagram
```text
sorted probabilities:
  the  0.50 ######################
  a    0.30 #############             running total
  an   0.10 ####                     0.50, 0.80, 0.90
  this 0.06 ##
  that 0.04 #
  ----------------------------------
  top-k = 2   : keep the, a              (fixed count)
  top-p = 0.85: keep the, a, an          (stop once total >= 0.85)
  then renormalise and sample
```
*The same distribution cut two ways: by count and by cumulative probability.*

## How It Works
- Get each token's probability and sort high to low.
- **Top-k:** keep the first k tokens, a fixed number whatever the shape of the distribution.
- **Top-p (nucleus):** add probabilities from the top until the running total reaches p, then stop. The shortlist grows when the model is unsure and shrinks when it is confident.
- **Renormalise** the remaining probabilities to sum to 1, then sample one token.
- Often combined with temperature. Providers differ in which they expose and in defaults; check docs.

## Example
```python
probs = [("the", .5), ("a", .3), ("an", .1), ("this", .06), ("that", .04)]
top_k = probs[:2]

top_p, total = [], 0
for word, p in probs:
    top_p.append(word); total += p
    if total >= 0.85:
        break

print([w for w, _ in top_k], top_p)
# ['the', 'a'] ['the', 'a', 'an']
```
Top-k always takes exactly 2 tokens. Top-p kept adding until the total reached 0.9, which passes 0.85.

## Watch Out
- A typical setup is a moderate temperature plus top-p; tuning one at a time is easier.
- For extraction or code, low temperature or greedy decoding is usually enough; truncation matters most for creative text.
- Top-p adapts to model confidence, which is why it is a popular default.
- Common mistake: changing temperature, top-k and top-p all at once, then not knowing which fixed or broke the output.

## Remember
Top-k keeps a fixed number of candidates, top-p keeps a fixed amount of probability.

## Script Overview
- **Hook:** "Temperature alone still lets a long tail of weird tokens through."
  - Show: face-to-camera, then the Diagram's bar list.
- **Point 1:** "Top-k keeps the k most likely tokens, whatever the distribution looks like."
  - Show: the Diagram's top-k line.
- **Point 2:** "Top-p keeps the smallest set whose probabilities add up to p."
  - Show: the Diagram's running total and top-p line.
- **Point 3:** "Top-p adapts to the model's confidence; change one setting at a time."
  - Show: text overlay: confident means short list, unsure means long list.
- **Example:** "On the same distribution, top-k of 2 keeps two words and top-p of 0.85 keeps three."
  - Show: the code block and its printed lists.
- **Takeaway:** "Top-k is a fixed count, top-p is a fixed slice of probability."
  - Show: face-to-camera with the Remember line overlaid.
