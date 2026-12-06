# Temperature: Controlling Response Variation

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#40)
- **Why it matters:** Temperature is the most common knob for making LLM output more predictable or more varied, and it affects reliability in production.

## Overview
Always picking the most likely token gives repetitive text, while plain sampling can drift into nonsense. Temperature is one dial between predictable and creative, with no retraining needed. It reshapes the probabilities before a token is picked.

## How It Works
- The model outputs logits (raw scores) per token. Divide each by temperature T, then apply softmax: p_i = e^(s_i / T) / sum of e^(s_j / T).
- **T below 1:** score gaps grow, so the distribution sharpens and the top choice dominates.
- **T = 1:** the model's normal distribution.
- **T above 1:** gaps shrink, so the distribution flattens and unlikely tokens get a real chance.
- **T near 0:** behaves like always picking the top token (greedy). Many APIs allow 0, but outputs may still vary slightly across runs because of hardware and implementation details.
- Valid ranges and defaults differ by provider; check docs.

## Example
```python
import math

def softmax_t(logits, t):
    e = [math.exp(s / t) for s in logits]
    return [round(v / sum(e), 2) for v in e]

for t in (0.5, 1.0, 2.0):
    print(t, softmax_t([2.0, 1.0, 0.1], t))
# 0.5 [0.86, 0.12, 0.02] / 1.0 [0.66, 0.24, 0.1] / 2.0 [0.5, 0.3, 0.19]
```
Same scores, three temperatures: the top token takes 86% at T=0.5 and about half at T=2. The ranking never changes, only the gaps.

## Watch Out
- Use low temperature for extraction, classification, SQL and factual Q&A; higher for brainstorming and creative writing.
- Low temperature does not make answers true; it only makes the model more consistent about what it already believes.
- Do not rely on temperature 0 for exact reproducibility; test it if you need determinism.
- Common mistake: raising temperature to fix a bad answer. Fix the prompt or the context instead.

## Remember
Temperature changes how adventurous the model is, not how correct it is.

## Script Overview
- **Hook:** "One number decides whether your LLM is boring, reliable or wild."
  - Show: face-to-camera with a slider graphic labelled temperature.
- **Point 1:** "Temperature divides the logits before softmax turns them into probabilities."
  - Show: text overlay of the softmax formula with T highlighted.
- **Point 2:** "Low temperature sharpens the distribution; high temperature flattens it."
  - Show: the printed output for T=0.5, 1 and 2 side by side.
- **Point 3:** "Use low for extraction and facts, higher for creative work."
  - Show: text overlay: facts low, creative high.
- **Example:** "The same scores give the top token 86%, 66% and 50% at three temperatures."
  - Show: the code block run in a terminal.
- **Takeaway:** "Temperature controls variety, not truth."
  - Show: face-to-camera with the Remember line overlaid.
