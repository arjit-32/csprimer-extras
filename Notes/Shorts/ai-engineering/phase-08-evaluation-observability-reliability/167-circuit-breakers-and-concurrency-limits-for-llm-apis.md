# Circuit Breakers and Concurrency Limits for LLM APIs

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#167)
- **Why it matters:** They stop one slow or failing LLM provider from taking down your whole application.

## Overview
LLM calls take seconds and tie up a worker or connection while waiting. If the provider slows down, requests pile up until memory and connections run out and unrelated parts of your app fail too.

## Diagram
```text
 CLOSED --failures > threshold--> OPEN (reject fast, use fallback)
   ^                                  |
   | trial calls succeed              | after cooldown
   +------------ HALF-OPEN <----------+   (a trial fails --> OPEN)
```
*Fail fast while the provider is down, then probe before closing.*

## How It Works
- **Circuit breaker:** above a failure threshold it opens and rejects calls immediately; after a cooldown a few trial calls decide whether to close.
- **Concurrency limit:** cap in-flight calls with a semaphore; queue or reject extras.
- **Timeouts:** always set them, shorter than the user's patience.
- **Fallbacks:** a cheaper model, cached answer, or an honest "try again shortly". Shed batch work first.

## Example
```python
import asyncio
sem = asyncio.Semaphore(5)          # at most 5 LLM calls at once
async def call_llm(i):
    async with sem:
        await asyncio.sleep(0.1)    # stand-in for the API call
        return i
```
- Run 20 with `asyncio.gather`: all finish, but never more than 5 at once.

## Watch Out
- Unbounded queues hide the problem until memory runs out.
- A fallback model that was never evaluated.

## Key Takeaways
- Cap concurrency so a burst cannot swamp you.
- A breaker fails fast instead of piling up waiters.
- Always have a tested fallback.

## Remember
Limit concurrency, set timeouts, trip the breaker, and always have a fallback that you have tested.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Microsoft Azure Architecture Center: Circuit Breaker pattern (state diagram)](https://learn.microsoft.com/azure/architecture/patterns/circuit-breaker) · credit: Microsoft
