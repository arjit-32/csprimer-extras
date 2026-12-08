# Fallback Models: What Can Go Wrong?

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#65)
- **Why it matters:** A fallback keeps you online during outages, but a different model is a different system with different behaviour.

## Overview
The primary provider can be down, rate limited or slow. Without a fallback you are down too; with a careless one you may be silently wrong or leaking data.

## Diagram
```text
request --> primary --ok------------------------------> answer
               |
         timeout / 5xx / repeated 429
               v
            backup --ok--> answer  (log it, alert: fallback active)
               |
              fail
               v
         clear error to the user

Risks on backup: format, quality, context size, data policy
```
*The fallback path is a different system with its own risks.*

## How It Works
- Trigger fallback on defined failures (timeouts, 5xx, repeated 429), not on bad requests.
- Risks: output format differences, weaker quality, different context window, tool-calling and safety behaviour.
- Prompts tuned for one model may behave differently on another, so run the same eval set on the fallback.
- Compliance: the fallback provider may be in another region or lack the contract approved for your data.
- Use timeouts and a circuit breaker so you do not double the load.

## Example
```python
def ask_with_fallback(prompt):
    for name in ["primary", "backup"]:
        try:
            return name, call(name, prompt)
        except TransientError:
            continue
    raise RuntimeError("all providers failed")
```

Returning `name` lets you log which model answered. Only transient errors trigger fallback; the unseen risk is the prompt behaving differently on `backup`.

## Watch Out
- Run evals against fallbacks before an outage, not during.
- Alert when fallback is active, and check data policy for every provider in the chain.
- Re-validate outputs; format drift is common, and the fallback might cost more.
- The classic mistake is a fallback that was never tested.

## Remember
A fallback you never tested is a hope, not a plan.

## Script Overview
- **Hook:** "Your fallback kicks in, answers quietly get worse, and nobody notices."
  - Show: Face-to-camera, then the diagram with the backup branch highlighted.
- **Point 1:** "A different model is a different system: format, tools, context size, quality."
  - Show: Diagram: the risks line at the bottom.
- **Point 2:** "Check compliance. Is the backup approved for your data and region?"
  - Show: Text overlay: 'Data policy for every provider'.
- **Point 3:** "Run your eval set on the fallback before the outage, not during."
  - Show: Text overlay: 'Test the fallback'.
- **Example:** "Loop over providers, return which one answered, and log it."
  - Show: Code block from Example, highlighting the returned name.
- **Takeaway:** "A fallback you never tested is a hope, not a plan."
  - Show: Face-to-camera with the Remember line as a text overlay.
