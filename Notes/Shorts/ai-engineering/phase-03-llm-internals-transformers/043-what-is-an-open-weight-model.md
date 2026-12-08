# What Is an Open-Weight Model?

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#43)
- **Why it matters:** Choosing between a hosted API and a downloadable model affects cost, privacy, control and how you deploy.

## Overview
Closed models are reachable only through a vendor's API. Open-weight models publish the trained parameters, so you can run them on your own hardware for data control, offline use or to avoid per-token fees.

## How It Works
- Open-weight: parameters are downloadable; training data and code may not be. Open source in the strict sense also releases code and ideally the training recipe.
- Licences vary, from permissive (Apache 2.0, MIT) to custom terms with usage limits. Read before commercial use.
- Families include Llama, Mistral, Qwen and Gemma; check the current model card.
- Running one needs memory for the weights. Quantisation (fewer bits per weight) shrinks it with some quality loss.
- Trade-off: control and privacy against hardware cost, ops work and often a quality gap.

## Example
```python
params = 7_000_000_000
for name, b in [("16-bit", 2), ("4-bit", 0.5)]:
    print(name, params * b / 1e9, "GB")   # 14.0 GB / 3.5 GB
```
Weight memory is parameters times bytes each. The KV cache and runtime overhead come on top.

## Watch Out
- Count the real cost of self-hosting: GPUs, serving, monitoring, upgrades, security. Many teams use both hosted and self-hosted.
- Open-weight does not mean free for any use, or equal in quality to the best closed model.

## Key Takeaways
- Open weights means you can download and run the model.
- It is not the same as open source or unconditional use.
- Weigh control and privacy against ops cost.

## Remember
Open weights mean you can run the model yourself, which is not the same as open source or free of conditions.
