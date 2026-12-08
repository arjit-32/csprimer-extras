# How to Handle LLM Rate Limits

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#63)
- **Why it matters:** Providers cap requests and tokens per minute; hitting the cap under load turns into user-facing errors.

## Overview
Providers cap requests per minute and tokens per minute. Without handling, a traffic spike becomes waves of 429 errors. Throttle on your side so the provider never has to say no.

## Diagram
```text
requests -> queue -> throttle (semaphore / token bucket) -> Provider
(interactive first)         ^                                  | 429
                            +------------ slow down -----------+
```
*Stay under the cap before it enforces itself.*

## How It Works
- Limits are per account or key; exact values depend on plan and provider.
- A 429 means slow down. Some providers return remaining quota and reset time in headers.
- Throttle client-side and queue, with interactive traffic ahead of batch.
- Degrade gracefully: smaller model, shorter output, or a clear "busy" message.

## Example
```python
sem = asyncio.Semaphore(5)      # at most 5 calls in flight

async def limited_call(prompt):
    async with sem:
        return await call_llm(prompt)
```
- Tokens-per-minute limits also need estimated token counts, plus backoff for the 429s that still happen.

## Watch Out
- Estimate tokens first so one huge request does not eat the quota.
- Retry storms make limits worse. Alert on sustained 429s.

## Key Takeaways
- Throttle yourself before the provider does.
- Queue, prioritise, and back off on 429.
- Sustained 429s mean more quota or routing.

## Remember
Respect the limit before it enforces itself on you.
