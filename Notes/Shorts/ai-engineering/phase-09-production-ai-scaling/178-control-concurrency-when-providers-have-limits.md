# Control Concurrency When Providers Have Limits

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#178)
- **Why it matters:** Without a concurrency cap you can hit provider limits and trigger a retry storm.

## Overview
Providers limit requests and tokens per window. A burst of hundreds of simultaneous calls mostly fails with rate-limit errors, retries add more load, and everything degrades. A concurrency cap smooths demand so you stay inside the limits.

## Diagram
```text
 burst --> [ semaphore: 5 in flight + bounded queue ] --> provider
                         | queue full
                         v
                  reject fast (429 / busy)
```
*Excess requests wait briefly or are rejected.*

## How It Works
- Cap in-flight calls with a semaphore, or a shared limiter across replicas.
- Extra requests wait in a bounded queue. When it is full, reject quickly instead of piling up.
- On rate-limit errors, back off with jitter and honour retry-after hints.
- A semaphore limits concurrency, not requests per minute. Pair it with a rate limiter if the provider limits RPM or TPM.

## Example
```python
sem = asyncio.Semaphore(5)

async def call_model(prompt):
    async with sem:          # at most 5 at once
        return await client.generate(prompt)
```
- Like customers queueing at five tills. Add a timeout on the wait so users do not hang.

## Watch Out
- A per-process cap multiplies by the number of replicas. Divide the provider limit across instances.
- Use separate pools so batch work cannot starve interactive users.

## Key Takeaways
- Cap in-flight calls, then queue briefly or reject.
- Retries multiply load, so combine them with caps and backoff.
- Track queue wait time as a metric.

## Remember
Cap concurrency and queue or reject the excess.
