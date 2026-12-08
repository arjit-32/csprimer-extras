# Why Activation Functions Matter

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#20)
- **Why it matters:** Without activation functions, a deep network is mathematically just one linear layer; they give depth its power.

## Overview
Stacking linear layers just gives another linear layer, which can only draw straight-line relationships. Real patterns like language and images are curved. Activation functions add the bend.

## How It Works
- After a layer's weighted sums, an activation transforms each value.
- ReLU outputs max(0, x): negatives become 0. Simple, fast, very common (GELU is common in transformers).
- Sigmoid squashes a number into 0 to 1 for yes/no probabilities.
- Softmax turns a list of scores into probabilities that sum to 1, to pick among classes or tokens.

## Example
```python
x = torch.tensor([-2.0, 0.0, 3.0])
print(torch.relu(x))              # tensor([0., 0., 3.])
print(torch.softmax(x, dim=0))    # about [0.0064, 0.0471, 0.9465]
```
- Softmax values sum to 1; the biggest score gets most of the share.

## Watch Out
- Defaults like ReLU or GELU are usually fine; activations are cheap next to matrix multiplications.
- The output layer's activation depends on the task: probabilities vs raw numbers.

## Key Takeaways
- Without nonlinearity, any stack of layers is one layer.
- ReLU for hidden layers, softmax for choosing among options.
- An LLM's final softmax produces next-token probabilities.

## Remember
Activations add the bend; without them the whole stack acts like one layer.
