# Why Word Order Matters to Language Models

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#31)
- **Why it matters:** Without position information a transformer treats a sentence as a bag of tokens, so 'dog bites man' and 'man bites dog' would look the same.

## Overview
Transformers process all tokens in parallel, and attention on its own has no sense of order. Without position information, "dog bites man" and "man bites dog" would look identical. Positional encoding adds a position signal to each token vector.

## Diagram
```text
+-------+     +-----------+     +-----------------+
| token | --> | embedding | --> | + position vec  | --> attention
+-------+     +-----------+     +-----------------+
  "dog"        what it is        where it sits (slot 1, 2, 3...)

Without the + step:  [dog bites man] == [man bites dog]
With the + step:     slot 1 dog  !=  slot 3 dog
```
*Position vectors are added to embeddings before attention runs.*

## How It Works
- **Problem:** self-attention compares tokens with each other but ignores their order, so shuffled tokens give the same set of raw scores.
- **Fix:** add position information to each token's embedding, so the vector says both "what" and "where".
- **Sinusoidal (original):** add fixed sine and cosine waves of different frequencies, e.g. PE(pos, 2i) = sin(pos / 10000^(2i/d)). Here pos is the position, i the dimension index, d the vector size. Each position gets a unique pattern.
- **Learned positions:** a table of position vectors trained with the model.
- **Rotary (RoPE):** widely used in modern models; encodes relative position by rotating query and key vectors.
- **Limit:** positions beyond the trained range can degrade quality, which links to context window size.

## Example
```python
emb = {"dog": [1, 0], "bites": [0, 1], "man": [1, 1]}

def bag(words):
    return [sum(emb[w][i] for w in words) for i in range(2)]

print(bag(["dog", "bites", "man"]), bag(["man", "bites", "dog"]))
# [2, 2] [2, 2]
```
Summing embeddings is order-blind: both sentences give the same result. Adding a different position vector to each slot breaks the tie.

## Watch Out
- You rarely touch positional encoding directly, but it limits the maximum context length.
- Long-context behaviour depends on how positions were trained and extended, so check vendor docs.
- Very long prompts can reduce quality even within the limit; test with your own data.
- Common mistake: believing the model reads left to right like a human. It sees all tokens at once and relies on position signals.

## Remember
Parallel processing is fast but order-blind, so positional encoding is what gives a transformer a sense of sequence.

## Script Overview
- **Hook:** "To a transformer, "dog bites man" and "man bites dog" are the same sentence."
  - Show: face-to-camera, then both sentences as text overlay with an equals sign.
- **Point 1:** "Attention compares all tokens in parallel, so it has no built-in sense of order."
  - Show: the Diagram's bottom line showing the two sentences as equal.
- **Point 2:** "Positional encoding adds a position vector to each token's embedding first."
  - Show: the Diagram's top row, highlighting the + step.
- **Point 3:** "Sine waves, learned tables or rotary embeddings do it; trained range limits context length."
  - Show: text overlay listing sinusoidal, learned, RoPE.
- **Example:** "Summing embeddings gives [2, 2] for both sentences, so order is lost."
  - Show: the Python code block and its printed output in a terminal.
- **Takeaway:** "Parallel is fast but order-blind, so positional encoding gives the model a sense of sequence."
  - Show: face-to-camera with the Remember line as text overlay.
