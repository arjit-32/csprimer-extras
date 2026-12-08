# Why Activation Functions Matter

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#20)
- **Why it matters:** Without activation functions, a deep network is mathematically just one linear layer; they are what give depth its power.

## Overview
Stacking linear layers just gives another linear layer, which can only draw straight-line relationships. Real patterns like language and images are curved and complex. Activation functions add the bend.

## How It Works
- After a layer computes its weighted sums, an activation transforms each value.
- ReLU outputs max(0, x): negatives become 0, positives pass through. Simple, fast, very common.
- Sigmoid squashes any number into 0 to 1, used for yes/no probabilities.
- Softmax turns a list of scores into probabilities that sum to 1, used to pick among classes or tokens; variants like GELU appear in modern transformers.
- Without nonlinearity, layer2(layer1(x)) collapses to a single linear map.

## Example
```python
import torch

x = torch.tensor([-2.0, 0.0, 3.0])
print(torch.relu(x))
print(torch.softmax(x, dim=0))
```
Output: `tensor([0., 0., 3.])` and softmax values about `[0.0064, 0.0471, 0.9465]`, summing to 1. The biggest score gets most of the share.

## Watch Out
- Defaults like ReLU or GELU are usually fine; activations are cheap next to matrix multiplications.
- Softmax at the end of an LLM turns scores for every token into next-token probabilities.
- Common mistake: forgetting the output layer's activation depends on the task (probabilities vs raw numbers).
- Common mistake: believing more layers always help without nonlinearity.

## Remember
Activations add the bend; without them the whole stack acts like one layer.

## Script Overview
- **Hook:** "A hundred layers without activations equal exactly one layer."
  - Show: Face-to-camera, then text overlay: 100 layers = 1 layer.
- **Point 1:** "Stacked linear layers collapse into one straight-line map."
  - Show: Text overlay: layer2(layer1(x)) = one linear map.
- **Point 2:** "ReLU zeroes negatives, and that bend lets networks learn complex patterns."
  - Show: Text overlay: ReLU = max(0, x), with a small sketch.
- **Point 3:** "Softmax turns scores into probabilities, like next-token odds."
  - Show: Text overlay: scores -> probabilities summing to 1.
- **Example:** "ReLU on minus 2, 0, 3 gives 0, 0, 3; softmax gives about 0.95 to the largest."
  - Show: Terminal running the Example code and showing both outputs.
- **Takeaway:** "Activations add the bend; without them depth is useless."
  - Show: Face-to-camera, Remember line as a text overlay.
