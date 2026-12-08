# Timeouts, Retries and Backoff for LLM APIs

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#62)
- **Why it matters:** LLM APIs are slow and occasionally fail; naive retries can turn a small blip into an outage.

## Overview
LLM calls hang, time out, or fail temporarily (429, overload, 5xx). With no limits, requests pile up. With instant retries, you hammer a struggling service.

## Diagram
```text
try 1 X (503)  wait ~1s + jitter
try 2 X (429)  wait ~2s + jitter
try 3 X (timeout) wait ~4s + jitter
try 4 OK, or give up and raise
400 / 401 -> never retried, fail at once
```
*Waits grow each attempt, jitter stops clients retrying in sync.*

## How It Works
- Set a timeout on every call, generous for full responses. For streams, also limit time to first token.
- Retry only transient errors: timeouts, 429, 5xx. Never 400 or 401.
- Exponential backoff (1s, 2s, 4s, capped) plus random jitter.
- Honour `Retry-After` and cap total attempts and elapsed time.

## Example
```python
for i in range(tries):
    try: return fn()
    except TransientError:
        if i == tries - 1: raise
        time.sleep(min(2 ** i, 20) + random.random())
```

## Watch Out
- Retries can stack (SDK plus your code). Do not retry inside retries.
- Make retried actions idempotent. A circuit breaker fails fast when a provider is dead.

## Key Takeaways
- Timeout everything.
- Retry only transient errors, with backoff and jitter.
- Budget for the worst-case latency and cost.

## Remember
Retry smartly, or you make the failure worse.
