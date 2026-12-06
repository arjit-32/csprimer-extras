# Training vs Inference: What's the Difference?

- **Series:** AI Engineering → Phase 2 — Machine Learning & Deep Learning Essentials (#12)
- **Why it matters:** Training is expensive and rare; inference is what your app does on every request, and it drives your running cost and latency.

## Overview
Training and inference are two different phases with different costs, hardware and timing. Mixing them up leads to wrong expectations, like thinking an API call is "learning" from your data. Training is years at school; inference is using that knowledge on the job.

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
- Training: run the model on many examples, measure errors, update parameters repeatedly. Needs lots of data and compute, done offline.
- Its output is a file of fixed parameters (the weights).
- Inference: load the weights and run input through once. No parameters change.
- Inference happens per request, so latency and cost per call matter.
- A model API call is inference; the provider's model doesn't change because of your request.

## Example
```python
from sklearn.linear_model import LinearRegression

model = LinearRegression()
model.fit([[1], [2], [3]], [2, 4, 6])   # TRAINING: parameters learned
print(model.coef_)                       # [2.]  frozen after fit
print(model.predict([[10]]))             # INFERENCE: uses frozen parameters
```
Output: `[2.]` then `[20.]`. `fit` changes the model; `predict` only uses it.

## Watch Out
- Training cost is paid once up front; inference cost is paid on every request and scales with traffic.
- Inference speed depends on model size, input length and hardware, so count it when choosing a big model.
- Common mistake: believing your prompts retrain the model; they don't unless a provider explicitly uses data for training under its policy.

## Remember
Training learns the weights; inference just uses them, on every request.

## Script Overview
- **Hook:** "Does the model learn from your API call? No."
  - Show: Face-to-camera, then a text overlay: API call = inference.
- **Point 1:** "Training is offline and costly, and it produces fixed weights."
  - Show: The diagram, left half.
- **Point 2:** "Inference applies those weights on every request, so it drives your cost and latency."
  - Show: The diagram, right half, with a request counter ticking.
- **Point 3:** "Most AI engineers work on the inference side."
  - Show: Face-to-camera with text overlay: you call, you do not train.
- **Example:** "fit learns the pattern; predict only uses it."
  - Show: Code: fit and predict lines, with the outputs next to them.
- **Takeaway:** "Training learns the weights; inference uses them on every request."
  - Show: Face-to-camera, Remember line as a text overlay.
