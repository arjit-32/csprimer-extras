# How Next-Token Prediction Works

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#30)
- **Why it matters:** All LLM output, from chat to code to JSON, comes from one repeated step, and understanding it explains randomness, speed and mistakes.

## Overview
Language has no single correct continuation, so the model expresses how likely each possible next token is. At every step it reads all tokens so far, scores the whole vocabulary, picks one, appends it, and repeats. This is autoregressive generation: each output becomes part of the next input.

## Diagram
```text
context tokens --> [ LLM ] --> scores (logits) for every token
                                      |
                                      v softmax
                          cat 0.66 | dog 0.24 | car 0.10
                                      |
                                      v pick one (greedy or sample)
   +------ append to context <--------+
   |
   +--> repeat until end-of-sequence or length limit
```
*Each output token becomes part of the next input.*

## How It Works
- Input: token IDs of the context so far; the network outputs one raw score (a logit) per vocabulary token.
- Softmax turns scores into probabilities that sum to 1: p_i = e^(s_i) / sum of e^(s_j), where e is about 2.718. Bigger score, bigger probability.
- Choose the highest (greedy) or sample from the distribution.
- Append and repeat until an end-of-sequence token or a length limit.
- Mistakes compound: one wrong token becomes context for the next ones.

## Example
Softmax on three made-up scores.
```python
import math

logits = {"cat": 2.0, "dog": 1.0, "car": 0.1}
exp = {w: math.exp(v) for w, v in logits.items()}
total = sum(exp.values())
print({w: round(e / total, 2) for w, e in exp.items()})
```
Output: `{'cat': 0.66, 'dog': 0.24, 'car': 0.1}`. `exp` makes scores positive and exaggerates differences; dividing by the total makes them sum to 1. A real model does this over tens of thousands of tokens.

## Watch Out
- Output is generated sequentially, so long answers take proportionally longer; streaming shows each token as produced.
- Temperature and top-p act on this probability distribution (covered in later topics).
- Some APIs return log probabilities, useful for judging confidence in classification-style tasks.
- Common mistake: expecting identical output every run; sampling means the same prompt can give different text.

## Remember
An LLM scores every token, picks one, appends it and repeats, so each wrong token can mislead everything after it.

## Script Overview
- **Hook:** "Every ChatGPT answer is one tiny step repeated thousands of times."
  - Show: Face-to-camera, then a streaming answer appearing token by token.
- **Point 1:** "The model scores every token in its vocabulary."
  - Show: The loop diagram, top row.
- **Point 2:** "Softmax turns scores into probabilities, and one token is chosen and appended."
  - Show: Diagram, softmax and pick steps highlighted.
- **Point 3:** "Mistakes compound, and sampling makes runs differ."
  - Show: Text overlay: one wrong token becomes context.
- **Example:** "Scores 2.0, 1.0 and 0.1 become 66, 24 and 10 percent."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "Predict, append, repeat, and each wrong token misleads what follows."
  - Show: Face-to-camera, Remember line as a text overlay.
