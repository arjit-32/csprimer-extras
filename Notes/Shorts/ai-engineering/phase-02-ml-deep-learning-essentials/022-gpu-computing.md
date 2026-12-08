# What GPUs Actually Accelerate

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#22)
- **Why it matters:** GPUs make large-model training and inference practical, and explain why model size, memory and cost behave as they do.

## Overview
Neural networks are mostly huge matrix multiplications: the same simple operation on enormous amounts of numbers. A CPU is a few expert chefs; a GPU is thousands of line cooks, which wins for 10,000 identical sandwiches.

## Diagram
```text
CPU: a few expert cores            GPU: thousands of simple cores
+------+ +------+                  +-+-+-+-+-+-+-+-+-+-+-+-+
| core | | core |                  |c|c|c|c|c|c|c|c|c|c|c|c|
+------+ +------+                  +-+-+-+-+-+-+-+-+-+-+-+-+
 complex, one at a time             same op on many numbers at once

weights must fit in VRAM:  7B params x 2 bytes = about 14 GB
```
*Matrix math splits into many identical steps, which suits a GPU.*

## How It Works
- Matrix multiplication breaks into many independent multiply-adds, ideal for thousands of cores.
- Data moves into GPU memory (VRAM), and the model weights have to fit there.
- CPU-GPU transfers are slow, so keep tensors on the device.
- Frameworks call optimized GPU libraries; TPUs serve the same purpose.

## Example
```python
dev = "cuda" if torch.cuda.is_available() else "cpu"
x = torch.randn(4096, 4096, device=dev)
y = x @ x
print(dev, y.shape)   # cuda torch.Size([4096, 4096]) on an NVIDIA GPU
```
- Same code either way; the big multiplication runs far faster on a GPU.

## Watch Out
- Weight memory is roughly parameters x bytes per parameter (7B at 2 bytes is about 14 GB), plus extra for working data.
- GPU time is the main cost of self-hosting; hosted APIs hide it in per-token pricing and can be cheaper for small or rare workloads.

## Key Takeaways
- GPUs win because neural networks are parallel matrix math.
- VRAM, not just compute, decides which models fit.
- Self-hosting vs API is a cost decision.

## Remember
GPUs win because neural networks are parallel matrix math, and VRAM decides which models fit.
