# Temperature: Controlling Response Variation

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#40)
- **Why it matters:** Temperature is the most common knob for making LLM output more predictable or more varied, and it affects reliability in production.

## Overview
Always picking the top token gives repetitive text; plain sampling can drift. Temperature reshapes the probabilities before a token is picked, with no retraining.

## How It Works
- Divide the logits by T, then softmax: p_i = e^(s_i / T) / sum of e^(s_j / T).
- T below 1 sharpens the distribution, so the top choice dominates.
- T = 1 is the model's normal distribution.
- T above 1 flattens it, so unlikely tokens get a real chance.
- T near 0 acts like greedy decoding, but outputs can still vary slightly across runs. Ranges and defaults differ by provider.

## Example
```python
import math
def softmax_t(l, t):
    e = [math.exp(s / t) for s in l]
    return [round(v / sum(e), 2) for v in e]
for t in (0.5, 1.0, 2.0): print(t, softmax_t([2.0, 1.0, 0.1], t))
# 0.5 [0.86, 0.12, 0.02] / 1.0 [0.66, 0.24, 0.1] / 2.0 [0.5, 0.3, 0.19]
```
The top token takes 86% at T=0.5 and about half at T=2. The ranking never changes, only the gaps.

## Watch Out
- Low temperature for extraction, classification, SQL and factual Q&A; higher for brainstorming and creative writing. Low does not mean true, only consistent.
- Do not raise temperature to fix a bad answer; fix the prompt or context. Do not rely on 0 for exact reproducibility.

## Key Takeaways
- Temperature sharpens or flattens the distribution.
- Low for reliable tasks, higher for creative ones.
- It changes adventurousness, not correctness.

## Remember
Temperature changes how adventurous the model is, not how correct it is.
