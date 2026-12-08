# Fallback Models: What Can Go Wrong?

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#65)
- **Why it matters:** A fallback keeps you online during outages, but a different model is a different system with different behaviour.

## Overview
When the primary provider is down, rate limited or slow, a fallback keeps you online. But the backup is a different system: it can be silently worse, differently formatted, or not approved for your data.

## Diagram
```text
request -> primary --ok--> answer
              | timeout / 5xx / repeated 429
              v
           backup --ok--> answer (log it, alert: fallback active)
              | fail
              v
        clear error to the user
```
*The fallback path has its own risks.*

## How It Works
- Trigger on transient failures only, not on bad requests.
- Risks on the backup: output format, quality, context window, tool-calling and safety behaviour.
- Run the same eval set on the fallback before you need it.
- Check compliance: region and contract for your data.

## Example
```python
for name in ["primary", "backup"]:
    try: return name, call(name, prompt)   # log which model answered
    except TransientError: continue
raise RuntimeError("all providers failed")
```

## Watch Out
- Re-validate outputs on the backup; format drift is common.
- Use timeouts and a circuit breaker so you do not double the load.

## Key Takeaways
- A fallback is a second system to test.
- Alert whenever it is active.
- Check data policy for every provider in the chain.

## Remember
A fallback you never tested is a hope, not a plan.
