# Training vs Inference: What's the Difference?

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#12)
- **Why it matters:** Training is expensive and rare; inference happens on every request and drives your running cost and latency.

## Overview
Training and inference are two phases with different costs, hardware and timing. Training is years at school; inference is using that knowledge on the job. An API call to a model is inference, not learning.

## Diagram
```text
TRAINING (offline, rare)            INFERENCE (every request)
+-------------+   update          +---------+   +---------------+
| many        |--> weights  ----> | weights |-->| prediction    |
| examples    |<-- error          | (frozen)|   | no learning   |
+-------------+                   +---------+   +---------------+
   expensive, once                   scales with traffic
```
*Training produces the weights; inference only reads them.*

## How It Works
- Training: run on many examples, measure errors, update parameters, repeat. Lots of data and compute, done offline.
- Its output is a file of fixed parameters (the weights).
- Inference: load the weights and run input through once; nothing changes.
- Inference cost and latency are paid per request and scale with traffic.

## Example
```python
model = LinearRegression()
model.fit([[1], [2], [3]], [2, 4, 6])   # TRAINING
print(model.coef_)                       # [2.]
print(model.predict([[10]]))             # INFERENCE: [20.]
```
- `fit` changes the model; `predict` only uses it.

## Watch Out
- Inference speed depends on model size, input length and hardware, so count it when choosing a big model.
- Your prompts don't retrain the model; the provider's model stays unchanged unless its data policy says otherwise.

## Key Takeaways
- Training learns the weights once; inference uses them every time.
- Your running cost is inference cost.
- A prompt is not training.

## Remember
Training learns the weights; inference just uses them, on every request.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Backblaze: AI 101 Training vs Inference (separate data-flow diagrams)](https://www.backblaze.com/blog/ai-101-training-vs-inference/) · credit: Backblaze
- [KodeKloud: Training vs Inference (house-price pipeline diagram)](https://notes.kodekloud.com/docs/Machine-Learning-Fundamentals/Data-and-Training-Basics/Training-vs-Inference/page) · credit: KodeKloud
