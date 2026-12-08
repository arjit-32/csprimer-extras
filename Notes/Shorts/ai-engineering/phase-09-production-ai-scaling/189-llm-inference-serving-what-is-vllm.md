# LLM Inference Serving: What Is vLLM?

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#189)
- **Why it matters:** If you self-host open models, serving them efficiently decides your GPU cost and throughput.

## Overview
A naive serving loop wastes the GPU: requests wait on each other and each conversation's attention state wastes memory. Inference servers like vLLM serve many users on one GPU with high throughput.

## How It Works
- The model generates one token at a time, and each request keeps a KV cache of attention state that eats GPU memory.
- **Continuous batching:** new requests join the running batch at each step and finished ones leave, so the GPU stays busy.
- **PagedAttention:** vLLM stores the KV cache in fixed-size blocks like virtual memory pages, wasting less memory and fitting more concurrent requests.
- vLLM exposes an OpenAI-compatible HTTP API, so apps switch endpoints with small changes.

## Example
```bash
vllm serve <model-name>
# then call it like any OpenAI-compatible endpoint
```
- Check current docs for flags. Your app sends normal chat requests while the server manages batching and memory.

## Watch Out
- Self-hosting suits data control, specific open models or high steady volume. Otherwise hosted APIs are simpler.
- Long contexts consume KV cache and cut concurrency, so load test with real prompt lengths.

## Key Takeaways
- Continuous batching keeps the GPU busy.
- Paged KV cache fits more users per GPU.
- Self-hosting means you own scaling, failover and security.

## Remember
Keep the GPU busy with continuous batching and waste less memory with a paged KV cache.
