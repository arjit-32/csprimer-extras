# What Is an Open-Weight Model?

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#43)
- **Why it matters:** Choosing between a hosted API and a downloadable model affects cost, privacy, control and how you deploy.

## Overview
Closed models are reachable only through a vendor's API: you cannot inspect, self-host or freely fine-tune them. Open-weight models release the trained parameters so you can run them on your own hardware, for data control, offline use or avoiding per-token fees.

## How It Works
- **Open-weight:** trained parameters are published for download; training data and code may not be.
- **Open source (strict sense):** code, ideally data and training recipe, are published under an open-source licence. Many "open" models are open-weight only.
- **Licences vary:** some are permissive (Apache 2.0, MIT), others have custom terms such as usage restrictions or limits for very large companies. Read before commercial use.
- **Families:** Llama, Mistral, Qwen, Gemma and others; availability and licences change, so check the current model card.
- **Running it:** needs memory for the weights. Quantisation (fewer bits per weight) shrinks memory with some quality loss.
- **Trade-offs:** control, privacy and no per-token fee, against hardware cost, ops work and often a gap to the best closed models.

## Example
```python
params = 7_000_000_000
for name, bytes_per in [("16-bit", 2), ("4-bit", 0.5)]:
    print(name, round(params * bytes_per / 1e9, 1), "GB")
# 16-bit 14.0 GB
# 4-bit 3.5 GB
```
Weight memory is parameters times bytes per parameter. This excludes the KV cache and runtime overhead, so real needs are higher.

## Watch Out
- Self-hosting suits strict data residency, offline use, high volume and custom fine-tuning; hosted APIs suit fast starts, top quality and low ops. Many teams use both.
- Count the real cost of self-hosting: GPUs, serving software, monitoring, upgrades and security.
- Check licence terms and model cards before shipping a product.
- Common mistake: assuming open-weight means free to use any way, or equal in quality to the best closed model.

## Remember
Open weights mean you can download and run the model yourself, which is not the same as open source or free of conditions.

## Script Overview
- **Hook:** "You can download an LLM and run it on your own server."
  - Show: face-to-camera, then a model download page.
- **Point 1:** "Open-weight means the trained parameters are published; data and code may not be."
  - Show: text overlay: open-weight versus open source.
- **Point 2:** "Licences differ, so read them before commercial use."
  - Show: text overlay: Apache, MIT, custom terms.
- **Point 3:** "You trade control and privacy against hardware, ops work and a possible quality gap."
  - Show: text overlay with two columns: gains and costs.
- **Example:** "A 7B model needs about 14 GB at 16-bit and 3.5 GB at 4-bit, for weights alone."
  - Show: the code block and its printed sizes.
- **Takeaway:** "Open weights give you control, not a free lunch."
  - Show: face-to-camera with the Remember line overlaid.
