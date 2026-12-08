# Gradient Descent Without the Heavy Math

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#17)
- **Why it matters:** Gradient descent is how almost every neural network, including LLMs, actually learns.

## Overview
A model can have billions of parameters, so you can't try every combination. Gradient descent is a cheap rule: nudge each parameter in the direction that reduces the loss, like feeling which way the ground slopes on a foggy hillside.

## Diagram
```text
loss
 |\
 | \  w0 (start)
 |  \_  step 1
 |    \_  step 2
 |      \_ step 3
 |        \___  minimum
 +----------------------- w
 each step: new = old - lr x gradient
```
*Step against the slope until the loss stops falling.*

## How It Works
- Start with random parameters and compute the loss.
- Compute the gradient: how the loss changes if each parameter moves (frameworks do this for you).
- Step against it: new = old - learning_rate x gradient.
- Too big a learning rate overshoots; too small is slow. Repeat until the loss stops improving.

## Example
Find w so that 3w = 12. Loss = (3w - 12)^2, gradient = 6 x (3w - 12).
```python
w, lr = 0.0, 0.05
for step in range(30):
    w -= lr * 6 * (3 * w - 12)
print(round(w, 3))   # about 4.0
```

## Watch Out
- Learning rate is among the most important settings; too high and the loss bounces or explodes.
- Real training uses mini-batches, and optimizers like Adam adapt step sizes. It finds a good solution, not a guaranteed best.

## Key Takeaways
- Training is stepping downhill on the loss, repeatedly.
- The learning rate sets step size.
- The model doesn't understand; it nudges numbers.

## Remember
Training is just stepping downhill on the loss, over and over.

## Visuals to Pull Up
- [Gradient descent explained visually, with loss and step behavior](https://metricgate.com/blogs/gradient-descent-explained-visually/) · credit: MetricGate
- [Interactive gradient descent simulation](https://dmccreary.github.io/linear-algebra/sims/gradient-descent) · credit: Dan McCreary
