# How to Estimate LLM Request Costs

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#66)
- **Why it matters:** LLM bills scale with tokens, so a feature that looks cheap in a demo can be expensive at volume.

## Overview
Providers charge by tokens, usually with different prices for input and output. Without estimates, costs surprise you after launch.

## How It Works
- Cost = input tokens x input price + output tokens x output price. Prices are usually per million tokens; look up the current price list.
- Input is everything you send: system prompt, history, retrieved documents, tool definitions.
- Output tokens often cost more per token than input.
- Count tokens with the provider's tokenizer or the usage field in responses.
- Multiply by requests per day, including retries, tool-loop steps and failed calls. Reasoning tokens, where used, are usually billed as output.

## Example
```python
def cost(in_tok, out_tok, in_price, out_price):  # prices per 1M tokens
    return in_tok / 1e6 * in_price + out_tok / 1e6 * out_price

# made-up prices: $2 in, $8 out per 1M
print(round(cost(3000, 500, 2, 8), 4))
```

Output: `0.01` ($0.006 input plus $0.004 output). At 100,000 requests a day that is about $1,000 a day. Prices are invented; use your provider's real ones.

## Watch Out
- Log input and output tokens and cost per request, feature and user; set budgets and alerts.
- Retrieved context and history are usually the biggest input cost.
- Main levers: cheaper models, caching (#70), shorter prompts.
- Estimating with the average prompt ignores long-tail requests.

## Remember
The bill follows the tokens, so measure the tokens.

## Script Overview
- **Hook:** "The demo cost two cents. At 100,000 requests a day, what does it cost?"
  - Show: Face-to-camera, then a calculator-style text overlay: 2 cents x 100,000.
- **Point 1:** "Cost is input tokens times input price, plus output tokens times output price."
  - Show: Text overlay: the formula in large type.
- **Point 2:** "Input is everything you send, and it is usually your biggest cost."
  - Show: Text overlay: 'system + history + documents + tools'.
- **Point 3:** "Count retries and tool-loop steps, and log cost per feature."
  - Show: Text overlay: 'Log cost per request and feature'.
- **Example:** "With made-up prices, 3,000 in and 500 out costs about one cent."
  - Show: Code block from Example and the printed output 0.01.
- **Takeaway:** "The bill follows the tokens, so measure the tokens."
  - Show: Face-to-camera with the Remember line as a text overlay.
