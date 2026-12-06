# What GPUs Actually Accelerate

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#22)
- **Why it matters:** GPUs make large-model training and inference practical, and explain why model size, memory and cost behave the way they do.

## Overview
Neural networks are mostly huge matrix multiplications: the same simple operation repeated on enormous amounts of numbers. A CPU is a few expert chefs; a GPU is thousands of line cooks, which wins for 10,000 identical sandwiches.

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
- A GPU has thousands of simple cores that do the same operation on many numbers at once.
- Matrix multiplication breaks into many independent multiply-adds, ideal for this.
- Data must first move into GPU memory (VRAM), and the model weights have to fit there.
- VRAM often limits which model you can run, and CPU-GPU transfers are slow.
- Frameworks call optimized GPU libraries; you mostly move tensors to the device. Chips like TPUs serve the same purpose.

## Example
```python
import torch

dev = "cuda" if torch.cuda.is_available() else "cpu"
x = torch.randn(4096, 4096, device=dev)
y = x @ x
print(dev, y.shape)
```
Output: `cuda torch.Size([4096, 4096])` with an NVIDIA GPU, otherwise `cpu ...`. Same code, but the big multiplication runs far faster on a GPU.

## Watch Out
- Rough weight memory = parameters x bytes per parameter (7B at 2 bytes is about 14 GB), plus extra for working data.
- GPU time is the main cost of self-hosting; hosted APIs hide it in per-token pricing, and small or rare workloads can be cheaper there.
- Common mistake: assuming a GPU speeds up everything; tiny or sequential work may not benefit.
- Common mistake: forgetting VRAM, not just compute, is the bottleneck.

## Remember
GPUs win because neural networks are parallel matrix math, and VRAM decides which models fit.

## Script Overview
- **Hook:** "Why do AI models need GPUs instead of CPUs?"
  - Show: Face-to-camera, then the CPU versus GPU diagram.
- **Point 1:** "Neural networks are mostly matrix multiplication, which is massively parallel."
  - Show: Text overlay: matrix multiply = many independent multiply-adds.
- **Point 2:** "A GPU has thousands of simple cores; a CPU has a few complex ones."
  - Show: The diagram, comparing both sides.
- **Point 3:** "VRAM size limits which models fit."
  - Show: Diagram bottom line: 7B x 2 bytes = 14 GB.
- **Example:** "Same code picks cuda or cpu; the big multiply runs far faster on GPU."
  - Show: Terminal running the Example code and printing the device.
- **Takeaway:** "GPUs win on parallel math, and VRAM decides what fits."
  - Show: Face-to-camera, Remember line as a text overlay.
