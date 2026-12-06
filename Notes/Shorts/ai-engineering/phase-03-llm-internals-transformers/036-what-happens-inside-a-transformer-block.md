# What Happens Inside a Transformer Block?

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#36)
- **Why it matters:** A transformer is just one block repeated many times, so knowing the block means knowing the whole architecture.

## Overview
Attention mixes information between tokens, but the model also needs to process each token, stay trainable when deep, and stack many layers. The transformer block packages these pieces, and a transformer is that block repeated dozens of times.

## Diagram
```text
  input x
    |----------------+
    v                |
 [ norm ]            |
    v                |
 [ multi-head attn ] |   tokens exchange information
    v                |
    (+) <------------+   residual: x + f(x)
    |----------------+
    v                |
 [ norm ] -> [ FFN ] |   each token processed alone
    (+) <------------+
    v
  next block (x dozens), then final vocabulary scores
```
*One pre-norm transformer block; the whole model is this repeated.*

## How It Works
- **Multi-head self-attention:** tokens gather context from each other.
- **Feed-forward network (FFN):** a small two-layer network applied to each token separately; it transforms what attention gathered and holds much of the parameters.
- **Residual connection:** adds the block's input to its output (x + f(x)), so information and gradients flow past the block and deep stacks train.
- **Layer normalisation:** rescales values to a stable range. Many modern models normalise before each sub-layer (pre-norm); the original paper normalised after.
- **Stacking:** each block's output feeds the next; after the last, a final layer turns each position's vector into scores over the vocabulary.

## Example
```python
def block(x):
    x = x + attention(norm(x))      # tokens exchange information
    x = x + feed_forward(norm(x))   # each token is processed
    return x

for layer in layers:                # e.g. dozens of blocks
    x = block(x)
```
A structural sketch, not runnable. `x + ...` is the residual connection, and shapes stay the same through every block.

## Watch Out
- Number of layers and hidden size determine parameter count, memory needs and speed.
- FFN layers are a large share of compute and parameters in most models.
- Some newer models replace the single FFN with a mixture of experts, activating only some experts per token (advanced; mention only).
- Common mistake: picturing attention as the whole model. FFNs and residuals matter just as much.

## Remember
A transformer is one block, attention then feed-forward with residuals, repeated many times.

## Script Overview
- **Hook:** "Every LLM is one small block copied dozens of times."
  - Show: face-to-camera, then the Diagram with a x N label.
- **Point 1:** "Attention lets tokens talk; the feed-forward network lets each token think alone."
  - Show: the Diagram, highlighting attention then the FFN.
- **Point 2:** "Residual connections and normalisation keep deep stacks stable and trainable."
  - Show: the Diagram's (+) arrows and norm boxes.
- **Point 3:** "Stack the blocks, then a final layer scores the vocabulary."
  - Show: the Diagram's bottom line.
- **Example:** "Two lines of pseudocode: add attention, add feed-forward, repeat."
  - Show: the code block on screen.
- **Takeaway:** "A transformer is one block, attention then feed-forward with residuals, repeated."
  - Show: face-to-camera with the Remember line overlaid.
