# How to Estimate LLM Request Costs

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#66)
- **Why it matters:** LLM bills scale with tokens, so a feature that looks cheap in a demo can be expensive at volume.

## Overview
Providers bill by tokens, with separate prices for input and output. Estimate before launch or the bill will surprise you.

## How It Works
- Cost = input tokens x input price + output tokens x output price. Prices are quoted per million tokens, so look up the current list.
- Input is everything you send: system prompt, history, retrieved docs, tool definitions.
- Output tokens usually cost more per token. Reasoning tokens, where used, are usually billed as output.
- Multiply by requests per day, including retries and tool-loop steps.

## Example
```python
def cost(i, o, pi, po):            # prices per 1M tokens
    return i / 1e6 * pi + o / 1e6 * po

cost(3000, 500, 2, 8)              # made-up prices -> 0.01
```
- $0.006 input + $0.004 output = $0.01 per request. At 100,000 requests a day that is about $1,000 a day.

## Watch Out
- Log tokens and cost per request, feature and user. Set budgets and alerts.
- Averages hide long-tail requests, and retrieved context is usually the biggest input cost.

## Key Takeaways
- The bill follows the tokens.
- Estimate with the formula, then measure real usage.
- Levers: cheaper models, caching, shorter prompts.

## Remember
The bill follows the tokens, so measure the tokens.
