# PyTorch Tensors: The Data Structure Behind Deep Learning

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#21)
- **Why it matters:** Everything in deep learning, from inputs to weights to outputs, is a tensor, so shape errors are the most common bug.

## Overview
Models do the same arithmetic on huge grids of numbers, and Python lists are slow with no shape rules. A tensor is a fast, uniform, multi-dimensional array, like a NumPy array with GPU support and automatic gradients.

## How It Works
- Shape: size along each dimension, such as (batch, features) = (32, 128).
- dtype: the number type (float32, int64), which sets memory and precision.
- device: CPU or GPU; operands must be on the same device.
- Operations apply to whole tensors at once; with `requires_grad`, PyTorch records them for gradients.

## Example
```python
a = torch.tensor([[1., 2., 3.], [4., 5., 6.]])   # shape (2, 3)
b = torch.tensor([[1.], [1.], [1.]])             # shape (3, 1)
print(a.shape, a.dtype)    # torch.Size([2, 3]) torch.float32
print(a @ b)               # tensor([[ 6.], [15.]])
```
- Inner sizes (3 and 3) match, giving shape (2, 1); a mismatch raises a shape error.

## Watch Out
- Shape mismatches are the top bug; print shapes while debugging.
- Mixing CPU and GPU tensors errors out; memory is elements x bytes, so float16 or bfloat16 halves it versus float32 at some precision cost.

## Key Takeaways
- A tensor is a grid of numbers with a shape, dtype and device.
- Check shape, dtype and device first when something breaks.
- Memory cost is elements x bytes per element.

## Remember
Know a tensor's shape, dtype and device, because shape mismatches are the usual bug.
