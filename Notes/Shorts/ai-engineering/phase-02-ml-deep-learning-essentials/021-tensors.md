# PyTorch Tensors: The Data Structure Behind Deep Learning

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#21)
- **Why it matters:** Everything in deep learning, from inputs to weights to outputs, is stored in tensors, so shape errors are the most common bug.

## Overview
Models do the same arithmetic on huge grids of numbers. Python lists are slow and have no shape rules. A tensor is a fast, uniform, multi-dimensional array, like a NumPy array with GPU support and automatic gradients.

## How It Works
- Shape: the size along each dimension, such as (batch, features) = (32, 128).
- dtype: the number type (float32, int64), which affects memory and precision.
- device: CPU or GPU; operations need tensors on the same device.
- Operations (add, multiply, matrix multiply) apply to whole tensors at once, with broadcasting for compatible shapes.
- With `requires_grad` on, PyTorch records operations so gradients can be computed.

## Example
```python
import torch

a = torch.tensor([[1., 2., 3.], [4., 5., 6.]])   # shape (2, 3)
b = torch.tensor([[1.], [1.], [1.]])             # shape (3, 1)
print(a.shape, a.dtype)
print(a @ b)                                      # matrix multiply
```
Output: `torch.Size([2, 3]) torch.float32` then `tensor([[ 6.], [15.]])`. Inner sizes (3 and 3) match, giving shape (2, 1); a mismatch raises a shape error.

## Watch Out
- Shape mismatches are the top beginner bug; print shapes while debugging.
- Memory cost is elements x bytes per element, which is why model size matters; float16 or bfloat16 cuts memory with some accuracy trade-offs.
- Common mistake: mixing tensors on CPU and GPU.
- Common mistake: converting back and forth to Python lists in a hot loop.

## Remember
A tensor is a grid of numbers; know its shape, dtype and device, because shape mismatches are the usual bug.

## Script Overview
- **Hook:** "The most common deep learning bug is a shape error."
  - Show: Terminal showing a shape mismatch error.
- **Point 1:** "Tensors are fast multi-dimensional arrays that run on GPUs and track gradients."
  - Show: Text overlay: shape, dtype, device.
- **Point 2:** "Always know the shape, dtype and device."
  - Show: Code: print(a.shape, a.dtype).
- **Point 3:** "Matrix multiply needs the inner sizes to match."
  - Show: Text overlay: (2,3) @ (3,1) -> (2,1), inner 3 = 3.
- **Example:** "A 2 by 3 times a 3 by 1 gives a 2 by 1."
  - Show: Terminal running the Example code and showing the output.
- **Takeaway:** "Check shape, dtype and device first."
  - Show: Face-to-camera, Remember line as a text overlay.
