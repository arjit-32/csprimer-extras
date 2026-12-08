# Why Token Counts Affect Cost

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#28)
- **Why it matters:** Hosted LLM pricing, latency and limits are driven by tokens, so token awareness is how you keep an AI feature affordable.

## Overview
Providers pay for GPU time, which scales with tokens processed and generated, so they bill per token. A long system prompt or chatty reply multiplied across thousands of users becomes a surprise bill.

## How It Works
- cost = input_tokens x input_price + output_tokens x output_price.
- Input is everything you send, every call: system prompt, chat history, retrieved documents, the question.
- Output usually costs several times more per token, because generation is sequential.
- Chat history is resent each turn, so input grows. Some providers discount repeated prompt prefixes (caching); check the docs.

## Example
Prices are made up, not real vendor prices.
```python
in_p, out_p = 1.00 / 1e6, 4.00 / 1e6   # hypothetical $ per token
print(3000 * in_p + 500 * out_p)        # 0.005
```
Half a cent per request is about $500 a day at 100,000 requests. The savings are in trimming retrieved text and instructions.

## Watch Out
- Log input and output tokens per request from the API usage fields, and track cost per feature.
- Agents and retries multiply calls, and every call resends the context.

## Key Takeaways
- You pay for every token in and out, on every call.
- Input size is usually where the volume is, output where the price is.
- Measure tokens per request before you scale.

## Remember
You pay for every token in and out, on every call, so measure before you scale.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Simon Willison: LLM Pricing Calculator (input/output token cost tool)](https://tools.simonwillison.net/llm-prices) · credit: Simon Willison
