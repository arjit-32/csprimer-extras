# What Is a Neural Network Layer?

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#18)
- **Why it matters:** Every LLM is a stack of layers; understanding one layer means understanding the building block of everything after.

## Overview
Simple formulas can't capture complex patterns like language or images. Stacking many simple layers lets a model build complex features out of simple ones. Each layer is a team of small judges: each weighs all the inputs and reports a score to the next layer.

## How It Works
- A neuron computes a weighted sum of inputs plus a bias.
- A layer is many neurons side by side: one matrix multiplication plus a bias, output = inputs x W + b.
- An activation function is applied after each layer.
- The weights and biases are the parameters training adjusts; "deep" means many stacked layers.

## Example
```python
layer = nn.Linear(3, 2)                      # 3 inputs -> 2 outputs
x = torch.tensor([[1.0, 2.0, 3.0]])
print(layer(x).shape)                         # torch.Size([1, 2])
print(sum(p.numel() for p in layer.parameters()))   # 8
```
- 8 parameters: 3 x 2 weights plus 2 biases, random until trained.

## Watch Out
- Parameter count drives memory and compute cost; a 7B model has about seven billion such numbers.
- Neurons aren't brain cells, just weighted sums, and without activations stacked layers collapse into one.

## Key Takeaways
- A layer is weights times inputs plus a bias.
- Stacking layers builds complexity.
- Parameters are the numbers training adjusts.

## Remember
A layer is weights times inputs plus a bias, and stacking layers builds complexity.

## Visuals to Pull Up
- [Animated lesson series on how neural network layers work](https://3blue1brown.com/neural-networks) · credit: 3Blue1Brown
