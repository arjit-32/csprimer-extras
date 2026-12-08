# Forward Pass vs Backpropagation

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#19)
- **Why it matters:** These two steps are the core loop of training every neural network, and the reason frameworks need autograd.

## Overview
To improve a network you need to know how each of millions of weights contributed to the error. Backpropagation computes that for all weights at once. Forward is a message passed down a chain and garbled; backward traces the blame so each link can fix its part.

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
- Forward pass: input flows through the layers to a prediction; compute the loss.
- Backward pass: apply the chain rule in reverse to get each weight's gradient.
- The optimizer moves each weight a small step against its gradient; clear gradients and repeat.
- Autograd records operations during the forward pass; at inference only forward runs.

## Example
```python
w = torch.tensor(1.0, requires_grad=True)
loss = (w * 3 - 12) ** 2        # forward pass
loss.backward()                  # backpropagation
print(loss.item(), w.grad.item())   # 81.0 -54.0
with torch.no_grad(): w -= 0.05 * w.grad   # update -> 3.7
```
- Negative gradient means increasing w lowers the loss.

## Watch Out
- Backward needs stored intermediate values, so training uses far more memory than inference.
- Forgetting to zero gradients between steps makes them accumulate.

## Key Takeaways
- Forward predicts, backward assigns blame, the optimizer updates.
- Backpropagation computes gradients; it is not the update itself.
- Training costs far more memory than inference.

## Remember
Forward predicts, backpropagation assigns blame, and the optimizer fixes the weights.

## Visuals to Pull Up
- [Animated intuition for what backpropagation is doing](https://www.3blue1brown.com/lessons/backpropagation) · credit: 3Blue1Brown
