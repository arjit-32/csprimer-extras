# Forward Pass vs Backpropagation

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#19)
- **Why it matters:** These two steps are the core loop of training every neural network, and the reason frameworks need autograd.

## Overview
To improve a network you need to know how each of millions of weights contributed to the error. Backpropagation computes that for all weights at once, instead of testing each separately. Forward is a message passed down a chain and garbled; backward traces the blame so each can fix their part.

## Diagram
```text
        forward pass
input --> [layers] --> prediction --> loss vs truth
                                         |
        backward pass (chain rule)       v
weights <-- [gradients per layer] <------+
   |
   +--> optimizer: w = w - lr x gradient --> repeat next batch
```
*Backprop only computes gradients; the optimizer does the updating.*

## How It Works
- Forward pass: input flows through the layers to a prediction; compute the loss against the truth.
- Backward pass (backpropagation): from the loss, apply the chain rule layer by layer in reverse to get each weight's gradient.
- Update: the optimizer moves each weight a small step against its gradient.
- Clear the gradients and repeat with the next batch.
- Autograd records operations during the forward pass so backward is automatic; at inference only the forward pass runs.

## Example
```python
import torch

w = torch.tensor(1.0, requires_grad=True)
loss = (w * 3 - 12) ** 2        # forward pass
loss.backward()                  # backpropagation
print(loss.item(), w.grad.item())
with torch.no_grad(): w -= 0.05 * w.grad   # update
print(w.item())
```
Output: `81.0`, `-54.0`, then about `3.7`. The gradient is 2 x 3 x (3 - 12) = -54; negative means increasing w lowers the loss.

## Watch Out
- The backward pass needs stored intermediate values, so training uses far more memory than inference.
- Forgetting to zero gradients between steps makes them accumulate, a classic bug.
- Common mistake: thinking backpropagation is the learning; it only computes gradients, the optimizer updates.
- Leaving autograd on during inference wastes memory.

## Remember
Forward predicts, backpropagation assigns blame, and the optimizer fixes the weights.

## Script Overview
- **Hook:** "How does a network know which of its millions of weights to fix?"
  - Show: Face-to-camera, then a row of weights with question marks.
- **Point 1:** "The forward pass predicts and computes the loss."
  - Show: The diagram, top row.
- **Point 2:** "Backpropagation gives every weight its gradient in one backward sweep."
  - Show: Diagram, tracing the return path.
- **Point 3:** "The optimizer then updates the weights; backprop alone changes nothing."
  - Show: Diagram, highlighting the optimizer step.
- **Example:** "Loss 81, gradient minus 54, and w moves from 1 to about 3.7."
  - Show: Terminal running the Example code and showing the three numbers.
- **Takeaway:** "Forward predicts, backprop assigns blame, the optimizer fixes."
  - Show: Face-to-camera, Remember line as a text overlay.
