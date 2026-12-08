# Why Word Order Matters to Language Models

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#31)
- **Why it matters:** Without position information a transformer treats a sentence as a bag of tokens, so "dog bites man" and "man bites dog" would look the same.

## Overview
Transformers process all tokens in parallel, and attention on its own ignores order. Positional encoding adds a position signal to each token vector so the model knows both what a token is and where it sits.

## Diagram
```text
token --> embedding (what) --> + position vector (where) --> attention

Without the + step:  [dog bites man] == [man bites dog]
```
*Position vectors are added to embeddings before attention runs.*

## How It Works
- Attention compares tokens with each other but not their order, so shuffled tokens give the same raw result.
- Fix: add a position vector to each embedding.
- Original paper: fixed sine and cosine waves of different frequencies, so each position gets a unique pattern.
- Modern models often use rotary embeddings (RoPE), which encode relative position by rotating query and key vectors.

## Example
```python
emb = {"dog": [1, 0], "bites": [0, 1], "man": [1, 1]}
bag = lambda ws: [sum(emb[w][i] for w in ws) for i in range(2)]
print(bag(["dog", "bites", "man"]), bag(["man", "bites", "dog"]))
# [2, 2] [2, 2]
```
Summing is order-blind: both sentences match. Adding a different position vector per slot breaks the tie.

## Watch Out
- Positions beyond the trained range degrade quality, which is one reason context length is limited.
- The model does not read left to right like a human; it sees all tokens at once plus position signals.

## Key Takeaways
- Attention alone cannot tell word order.
- Position vectors are added to token embeddings.
- Positional design limits usable context length.

## Remember
Parallel processing is fast but order-blind, so positional encoding gives a transformer its sense of sequence.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IBM: What is positional encoding?](https://www.ibm.com/think/topics/positional-encoding) · credit: IBM
- [Medium: positional encoding explained (heatmap and curves code)](https://medium.com/@nikhil2362/positional-encoding-explained-a-deep-dive-into-transformer-pe-65cfe8cfe10b) · credit: Nikhil, Medium
