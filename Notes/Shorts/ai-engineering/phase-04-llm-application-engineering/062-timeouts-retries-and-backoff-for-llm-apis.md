# Timeouts, Retries and Backoff for LLM APIs

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#62)
- **Why it matters:** LLM APIs are slow and occasionally fail; naive retries can turn a small blip into an outage.

## Overview
Calls can hang, time out, or return temporary errors (rate limits, overload, 5xx). Without limits, requests pile up; with instant retries, you hammer an already struggling service.

## Diagram
```text
attempt 1 --X (503)
           wait ~1s + jitter
attempt 2 --X (429)
           wait ~2s + jitter
attempt 3 --X (timeout)
           wait ~4s + jitter
attempt 4 --> OK, or give up and raise

400 / 401 --> never retried, fail at once
```
*Waits grow each attempt; jitter keeps clients from retrying in sync.*

## How It Works
- Set a timeout on every call; LLM calls are slow, so be generous for full responses and consider a separate time-to-first-token limit when streaming.
- Retry only transient errors (timeouts, 429, 5xx). Never retry 400 or 401; they fail the same way.
- Backoff waits longer after each failure (for example 1s, 2s, 4s), capped; jitter adds randomness so clients do not retry in sync.
- Respect a `Retry-After` header if sent, and cap total attempts and elapsed time.

## Example
```python
import random, time

def with_retry(fn, tries=4):
    for i in range(tries):
        try:
            return fn()
        except TransientError:
            if i == tries - 1: raise
            time.sleep(min(2 ** i, 20) + random.random())
```

`2 ** i` gives 1, 2, 4, 8 seconds capped at 20, and `random.random()` is the jitter. Non-transient errors are not caught, so they surface immediately.

## Watch Out
- Retries multiply cost and latency; budget for the worst case.
- Make retried actions idempotent, especially tool calls with side effects.
- Retries can stack across layers (SDK plus your code); do not retry inside retries.
- A circuit breaker makes a dead provider fail fast. The classic mistake is no timeout at all.

## Remember
Retry smartly, or you make the failure worse.

## Script Overview
- **Hook:** "A two-second provider hiccup, and your app retries ten thousand times instantly."
  - Show: Face-to-camera, then a terminal scrolling error lines quickly.
- **Point 1:** "Put a timeout on every call, or one request can hang forever."
  - Show: Text overlay: 'No timeout = no limit'.
- **Point 2:** "Retry only errors that can heal: timeouts, 429, 5xx. Never bad requests."
  - Show: Diagram: the failed attempts versus the 400/401 line.
- **Point 3:** "Back off with jitter, obey Retry-After, and cap attempts and total time."
  - Show: Diagram: the growing wait lines.
- **Example:** "Four tries with growing sleeps plus randomness, then the error surfaces."
  - Show: Code block from Example, highlighting 2 ** i and random.random().
- **Takeaway:** "Retry smartly, or you make the failure worse."
  - Show: Face-to-camera with the Remember line as a text overlay.
