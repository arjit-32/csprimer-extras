# How Next-Token Prediction Works

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#30)
- **Why it matters:** All LLM output, from chat to code to JSON, comes from one repeated step, and understanding it explains randomness, speed and mistakes.

## Overview
At every step the model reads all tokens so far, scores the whole vocabulary, picks one token, appends it, and repeats. This is autoregressive generation: each output becomes part of the next input.

## Diagram
```text
context --> [ LLM ] --> logits for every token --> softmax
                          cat 0.66 | dog 0.24 | car 0.10
                                      |  pick one (greedy or sample)
   +------ append to context <--------+
   +--> repeat until end-of-sequence or length limit
```
*Each output token becomes part of the next input.*

## How It Works
- The network outputs one raw score (logit) per vocabulary token.
- Softmax turns scores into probabilities that sum to 1: p_i = e^(s_i) / sum of e^(s_j).
- Pick the top token (greedy) or sample from the distribution.
- Append and repeat. One wrong token becomes context for everything after it.

## Example
```python
import math
logits = {"cat": 2.0, "dog": 1.0, "car": 0.1}
exp = {w: math.exp(v) for w, v in logits.items()}
print({w: round(e / sum(exp.values()), 2) for w, e in exp.items()})
# {'cat': 0.66, 'dog': 0.24, 'car': 0.1}
```
`exp` makes scores positive and exaggerates gaps; dividing by the total makes them sum to 1.

## Watch Out
- Generation is sequential, so long answers take proportionally longer. Streaming shows each token as produced.
- Sampling means the same prompt can give different text each run.

## Key Takeaways
- An LLM scores every token, picks one, and repeats.
- Softmax turns raw scores into probabilities.
- Sampling is why outputs vary and errors compound.

## Remember
An LLM scores every token, picks one, appends it and repeats, so each wrong token can mislead everything after it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [LLM Inference Explorer: interactive logits, softmax and sampling](https://viz.osteele.com/llm-visualizations/decoding.html) · credit: Oliver Steele
- [Hugging Face blog: next token prediction with GPT (probability charts)](https://huggingface.co:443/blog/alonsosilva/nexttokenprediction) · credit: Alonso Silva, Hugging Face
