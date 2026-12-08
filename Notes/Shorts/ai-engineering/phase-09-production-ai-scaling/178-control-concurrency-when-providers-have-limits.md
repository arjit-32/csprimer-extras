# Control Concurrency When Providers Have Limits

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#178)
- **Why it matters:** Without a concurrency cap you can overload yourself or hit provider limits and trigger a retry storm.

## Overview
Providers limit requests and tokens per time window. If a burst of users fires hundreds of simultaneous calls, most fail with rate-limit errors, retries add more load, and everything degrades. Concurrency control smooths demand so you stay inside the limits.

## Diagram
```text
 burst of requests
 +-----+ +-----+ +-----+ ...
    |       |       |
    v       v       v
 +---------------------------+   full?   +-----------+
 | Semaphore: 5 in flight    | --------> | Reject    |
 | bounded wait queue        |           | (429/busy)|
 +---------------------------+           +-----------+
              |  max 5 at once
              v
        +-----------+
        | Provider  |
        +-----------+
```
*A cap plus a bounded queue smooths bursts; the excess waits or is rejected.*

## How It Works
- Cap in-flight calls with a semaphore per process, or a shared limiter.
- Extra requests wait in a bounded queue; when it is full, reject quickly (backpressure) instead of piling up forever.
- Use priorities: interactive chat ahead of batch jobs.
- On rate-limit errors, back off with jitter and honour retry-after hints if the provider gives them.
- Size the cap as the provider limit divided by the number of instances.

## Example
```python
import asyncio
sem = asyncio.Semaphore(5)

async def call_model(prompt):
    async with sem:          # at most 5 at once
        return await client.generate(prompt)
```
Calls beyond five wait their turn, like extra customers queueing at a fixed number of tills. Add a timeout on the wait so users do not hang forever.

## Watch Out
- A per-process limit that ignores the number of replicas can exceed the global limit.
- Use separate pools for interactive and batch traffic so batch cannot starve users.
- Retries multiply load; combine them with caps and circuit breakers.
- Track queue wait time as a metric.

## Remember
Cap concurrency and queue or reject the excess, rather than letting a burst hit the provider all at once.

## Script Overview
- **Hook:** "A traffic burst can make every single model call fail."
  - Show: face-to-camera, then a terminal full of 429 errors
- **Point 1:** "Providers limit requests and tokens, and retries just add more load."
  - Show: text overlay: limit, retry, more load, loop arrow
- **Point 2:** "Cap in-flight calls with a semaphore; queue extras in a bounded queue."
  - Show: the diagram, tracing a request through the semaphore
- **Point 3:** "Divide the provider limit across replicas, and keep batch separate from chat."
  - Show: text overlay: limit divided by replicas, two separate pools
- **Example:** "An asyncio semaphore of five lets only five model calls run at once."
  - Show: the semaphore code block in the editor
- **Takeaway:** "Cap concurrency, then queue or reject the excess."
  - Show: face-to-camera with the Remember line as text overlay
