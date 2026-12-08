# Why Token Counts Affect Cost

- **Series:** AI Engineering → Phase 3 — LLM Internals & Transformers (#28)
- **Why it matters:** Hosted LLM pricing, latency and limits are driven by tokens, so token awareness is how you keep an AI feature affordable.

## Overview
Providers pay for GPU time, which scales with tokens processed and generated, so pricing is per token. Without token awareness, a long system prompt or chatty reply multiplies across thousands of users and a surprise bill arrives.

## How It Works
- cost = input_tokens x input_price + output_tokens x output_price.
- Input tokens: system prompt, chat history, retrieved documents and the question, all billed every call.
- Output tokens: the generated reply, usually priced higher because generation is sequential and slower.
- Prices are quoted per million tokens and differ per model and vendor; check the current pricing page.
- Chat history is resent each turn, so input grows. Some providers discount repeated prompt prefixes (caching); details vary, so read the docs.

## Example
Prices are made up for illustration, not real vendor prices.
```python
input_price = 1.00 / 1_000_000    # hypothetical $ per input token
output_price = 4.00 / 1_000_000   # hypothetical $ per output token
prompt_tokens, reply_tokens = 3000, 500
cost = prompt_tokens * input_price + reply_tokens * output_price
print(round(cost, 4))             # 0.005
```
Half a cent per request; at 100,000 requests a day that is about $500 a day. Trimming retrieved documents and instructions is where savings are.

## Watch Out
- Log input and output tokens per request from the API's usage fields; track cost per feature and user.
- Trim short system prompts, top chunks only, summarised history; cap output with a max-tokens setting.
- Use smaller, cheaper models for easy tasks.
- Common mistake: forgetting agents and retries multiply calls, and every call re-sends the context.

## Remember
You pay for every token in and out, on every call, so measure tokens per request before you scale.

## Script Overview
- **Hook:** "Your AI feature is cheap in testing and expensive in production. Why?"
  - Show: Face-to-camera, then a bill growing on screen.
- **Point 1:** "Cost is input tokens plus output tokens, each with its own price."
  - Show: Text overlay of the cost formula.
- **Point 2:** "Chat history is resent every turn, so input keeps growing."
  - Show: Text overlay: turn 1, turn 5, turn 20 token counts.
- **Point 3:** "Trim prompts, cap output, use cheaper models for easy tasks."
  - Show: Text overlay listing the three levers.
- **Example:** "3000 in and 500 out costs half a cent, about 500 dollars a day at 100k requests."
  - Show: Terminal running the Example code, with an overlay saying prices are illustrative.
- **Takeaway:** "Measure tokens per request before you scale."
  - Show: Face-to-camera, Remember line as a text overlay.
