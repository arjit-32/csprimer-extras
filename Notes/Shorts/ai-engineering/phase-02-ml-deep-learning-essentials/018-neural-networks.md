# What Is a Neural Network Layer?

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#18)
- **Why it matters:** Every LLM is a stack of layers; understanding one layer means understanding the building block of everything after.

## Overview
Simple formulas can't capture complex patterns like language or images. Stacking many simple layers lets a model build complex features out of simple ones. Each layer is a team of small judges: each weighs all the inputs and reports a score for the next layer.

## How It Works
- A neuron computes a weighted sum of inputs plus a bias: sum(input x weight) + bias.
- A layer is many neurons side by side; in practice it's one matrix multiplication plus a bias: output = inputs x W + b.
- A nonlinearity (activation function) is applied after each layer.
- The weights and biases are the parameters training adjusts.
- Layers stacked in sequence form a network; "deep" means many layers.

## Example
```python
import torch.nn as nn, torch

layer = nn.Linear(3, 2)          # 3 inputs -> 2 outputs
x = torch.tensor([[1.0, 2.0, 3.0]])
print(layer(x).shape)
print(sum(p.numel() for p in layer.parameters()))
```
Output: `torch.Size([1, 2])` then `8`. Parameters: 3 x 2 weights plus 2 biases. Values are random until trained.

## Watch Out
- Parameter count determines memory and compute cost; a 7B model has about seven billion such numbers.
- Layers come ready-made in frameworks like PyTorch; you rarely code them by hand.
- Common mistake: picturing neurons as brain cells; they're just weighted sums.
- Common mistake: forgetting that without activation functions, stacked layers collapse into one.

## Remember
A layer is weights times inputs plus a bias, and stacking layers is what builds complexity.

## Script Overview
- **Hook:** "Every LLM is just layers stacked on layers."
  - Show: Face-to-camera, then a text overlay of boxes stacked on boxes.
- **Point 1:** "A layer is a matrix multiply plus a bias."
  - Show: Text overlay: output = inputs x W + b.
- **Point 2:** "Weights and biases are what training learns."
  - Show: Text overlay: parameters = weights + biases.
- **Point 3:** "Stacking, with activations in between, builds complex patterns."
  - Show: Text overlay: layer, activation, layer, activation.
- **Example:** "nn.Linear(3, 2) has exactly 8 parameters."
  - Show: Terminal running the Example code, showing shape and 8.
- **Takeaway:** "A layer is weights times inputs plus a bias; stacking builds complexity."
  - Show: Face-to-camera, Remember line as a text overlay.
