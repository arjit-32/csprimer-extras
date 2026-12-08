# How to Handle LLM Rate Limits

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#63)
- **Why it matters:** Providers cap requests and tokens per minute; hitting the cap under load turns into user-facing errors.

## Overview
Providers protect capacity with limits, usually on requests per minute and tokens per minute. Without handling, traffic spikes cause waves of 429 errors.

## Diagram
```text
 incoming     +-------+     +----------------+     +----------+
 requests --->| queue |---->| throttle       |---->| Provider |
              +-------+     | (semaphore /   |     +----------+
        interactive         |  token bucket) |          |
        before batch        +----------------+          | 429
                                    ^                   v
                                    +--- slow down -----+
```
*Throttle on your side so the provider never has to say 429.*

## How It Works
- Limits are typically per account or key, measured in requests and tokens; exact values depend on your plan and provider.
- A 429 means slow down; some providers return remaining quota and reset time in headers.
- Client-side throttling (such as a token bucket) keeps your outgoing rate below the cap.
- Queue requests and process with limited concurrency; prioritise interactive over batch.
- Degrade gracefully: smaller model, shorter output, or a clear "busy" message.

## Example
```python
import asyncio

sem = asyncio.Semaphore(5)  # at most 5 calls in flight

async def limited_call(prompt):
    async with sem:
        return await call_llm(prompt)
```

The semaphore caps concurrency, a simple first step. Token-per-minute limits also need estimated token counts (#66), plus backoff for the 429s that still happen.

## Watch Out
- Estimate tokens before sending so one huge request does not eat the quota.
- Use separate limits or keys for batch and interactive traffic where the provider allows.
- Alert on 429 rate; sustained 429s mean you need more quota or routing (#64).
- Retry storms make the limit worse.

## Remember
Respect the limit before it enforces itself on you.

## Script Overview
- **Hook:** "Launch day goes well, traffic spikes, and half your users see a 429."
  - Show: Screen recording of a terminal filling with 429 errors.
- **Point 1:** "Providers cap requests and tokens per minute. One giant prompt can eat the quota."
  - Show: Text overlay: 'Requests/min + tokens/min'.
- **Point 2:** "Throttle first: a semaphore or token bucket, plus a queue for the extras."
  - Show: Diagram: queue and throttle boxes.
- **Point 3:** "Serve interactive users first and degrade gracefully under pressure."
  - Show: Diagram: the 'interactive before batch' note.
- **Example:** "A semaphore caps concurrent calls at five."
  - Show: Code block from Example, highlighting Semaphore(5).
- **Takeaway:** "Respect the limit before it enforces itself on you."
  - Show: Face-to-camera with the Remember line as a text overlay.
