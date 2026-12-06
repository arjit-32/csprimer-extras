# LLM Inference Serving: What Is vLLM?

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#189)
- **Why it matters:** If you self-host open models, serving them efficiently decides your GPU cost and throughput.

## Overview
Running a model with a naive loop wastes the GPU: requests wait for each other and each conversation's attention state uses memory inefficiently. Inference servers like vLLM serve many users on the same GPU with high throughput, which decides your cost if you self-host open models.

## How It Works
- The model generates one token at a time; each request keeps a KV cache of attention state, which uses a lot of GPU memory.
- **Continuous batching:** new requests join the running batch at each step and finished ones leave, so the GPU stays busy (a bus that keeps picking up passengers).
- **PagedAttention** (vLLM's idea): the KV cache is stored in fixed-size blocks like virtual memory pages, wasting less memory and allowing more concurrent requests.
- vLLM exposes an OpenAI-compatible HTTP API, so apps can switch endpoints with small changes.
- Other options exist (for example TGI, TensorRT-LLM); compare for your hardware and model.

## Example
```bash
vllm serve <model-name>
# then call it like an OpenAI-compatible endpoint
```
Typical usage; check the current docs for exact flags. The server loads weights onto the GPU and manages batching and memory; your app sends normal chat requests.

## Watch Out
- Self-hosting suits data control, specific open models or high steady volume; otherwise hosted APIs are simpler.
- Long contexts consume KV cache and reduce concurrency; load test with your real prompt lengths.
- Monitor queue time, tokens per second, time-to-first-token and GPU memory.
- You own upgrades, scaling, failover and security of the model server.

## Remember
An inference server keeps the GPU busy with continuous batching and wastes less memory with paged KV cache.

## Script Overview
- **Hook:** "A naive model loop leaves your expensive GPU mostly idle."
  - Show: face-to-camera with a text overlay: GPU idle
- **Point 1:** "Continuous batching lets requests join and leave the batch at every step."
  - Show: hand-drawn timeline with requests joining and leaving a batch
- **Point 2:** "PagedAttention stores the KV cache in blocks, so more requests fit."
  - Show: hand-drawn memory blocks like pages, labelled KV cache
- **Point 3:** "Self-hosting means you own scaling, failover and security."
  - Show: text overlay: scaling, failover, security
- **Example:** "One vllm serve command gives an OpenAI-compatible endpoint."
  - Show: the bash code block in a terminal
- **Takeaway:** "Keep the GPU busy and memory tight."
  - Show: face-to-camera with the Remember line as text overlay
