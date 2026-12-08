# What Happens Inside a Transformer Block?

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#36)
- **Why it matters:** A transformer is just one block repeated many times, so knowing the block means knowing the whole architecture.

## Overview
A transformer block mixes information between tokens with attention, then processes each token with a small network. The model is that block stacked dozens of times.

## Diagram
```text
  x --> [ norm ] --> [ multi-head attn ] --> (+ x)   tokens exchange info
    --> [ norm ] --> [ feed-forward ]    --> (+)     each token processed
    --> next block (x dozens) --> vocabulary scores
```
*One pre-norm block; (+) is the residual connection.*

## How It Works
- Multi-head attention: tokens gather context from each other.
- Feed-forward network (FFN): a two-layer network applied to each token separately; it holds a large share of the parameters.
- Residual connection: output = x + f(x), so information and gradients flow past the block and deep stacks train.
- Layer norm keeps values in a stable range. Many modern models normalise before each sub-layer (pre-norm); the original paper normalised after.

## Example
```python
def block(x):
    x = x + attention(norm(x))      # tokens exchange information
    x = x + feed_forward(norm(x))   # each token is processed
    return x
for layer in layers: x = block(x)   # dozens of blocks
```
A structural sketch, not runnable. Shapes stay the same through every block.

## Watch Out
- Layer count and hidden size set parameter count, memory and speed.
- Attention is not the whole model: FFNs and residuals matter just as much.

## Key Takeaways
- A transformer is one block repeated many times.
- Each block is attention, then feed-forward, both with residuals.
- Depth and width set the model's size and cost.

## Remember
A transformer is one block, attention then feed-forward with residuals, repeated many times.

## Visuals to Pull Up
- [Illustrated walkthrough of self-attention, multi-head attention and the encoder-decoder stack](https://jalammar.github.io/illustrated-transformer/) · credit: Jay Alammar
