# Circuit Breakers and Concurrency Limits for LLM APIs

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#167)
- **Why it matters:** They stop one slow or failing LLM provider from taking down your whole application.

## Overview
LLM calls take seconds and tie up a worker or connection while waiting. If the provider slows down, requests pile up, memory and connections run out, and unrelated parts of your app fail too. Provider rate limits also cap how many calls you can make.

## Diagram
```text
            failures > threshold
   +--------+ ------------------> +--------+
   | CLOSED |                     |  OPEN  | rejects fast,
   | normal |                     +--------+ uses fallback
   +--------+                          |
        ^                              | after cooldown
        |   trial calls succeed        v
        +---------------------- +-----------+
                                | HALF-OPEN | few trial calls
                                +-----------+ (fail --> OPEN)
```
*A circuit breaker fails fast while the provider is down, then probes before closing.*

## How It Works
- **Circuit breaker:** track recent failures and timeouts. Above a threshold the circuit opens and rejects calls immediately (fail fast). After a cooldown, a few trial calls go through (half-open); if they succeed it closes again.
- **Concurrency limit (bulkhead):** cap in-flight LLM calls, e.g. with a semaphore, and queue or reject extras.
- **Timeouts:** always set them, shorter than the user's patience.
- **Fallbacks when open or full:** a smaller or alternate model, a cached answer, retrieval-only result, or an honest "try again shortly".
- **Load shedding:** drop low-priority work (batch jobs) first, keep interactive requests.

## Example
```python
import asyncio
sem = asyncio.Semaphore(5)          # at most 5 LLM calls at once

async def call_llm(i):
    async with sem:
        await asyncio.sleep(0.1)    # stand-in for the API call
        return i

async def main():
    print(len(await asyncio.gather(*(call_llm(i) for i in range(20)))))
asyncio.run(main())
```
Output: `20`. All 20 finish, but never more than 5 run at once, so a burst cannot swamp the provider or your server.

## Watch Out
- Unbounded queues hide the problem until memory runs out.
- A fallback model that was never evaluated or tested.
- Breaker thresholds so sensitive that normal noise trips them.
- Keep separate limits per provider, model and priority class, and surface breaker state in dashboards and alerts.

## Remember
Limit concurrency, set timeouts, trip the breaker, and always have a fallback that you have tested.

## Script Overview
- **Hook:** "One slow LLM provider should not take your whole app down."
  - Show: Face-to-camera, then a text overlay of workers all stuck waiting.
- **Point 1:** "Slow calls pile up and exhaust workers, memory and connections."
  - Show: Text overlay: a queue growing, a memory bar filling.
- **Point 2:** "A circuit breaker opens after failures, rejects fast, then probes half-open."
  - Show: The state diagram, tracing each arrow.
- **Point 3:** "A concurrency limit caps in-flight calls, and fallbacks cover open or full states."
  - Show: Overlay: 'smaller model, cache, or try again shortly'.
- **Example:** "A semaphore of five lets twenty requests finish, never more than five at once."
  - Show: The Example code block running, printing 20.
- **Takeaway:** "Limit concurrency, set timeouts, trip the breaker, keep a tested fallback."
  - Show: Face-to-camera with the Remember line as a text overlay.
