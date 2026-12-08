# Why Retries Can Make an Outage Worse

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#166)
- **Why it matters:** Naive retries multiply load on an already struggling API and can turn a blip into a full outage.

## Overview
Transient failures (429, 503, timeouts) are common with LLM APIs, so retrying is reasonable. But if every client retries immediately, a slow service gets more traffic exactly when it is weakest. Layers amplify it: three layers retrying 3 times each means 27 calls.

## Diagram
```text
user action
 |-- app retries x3
      |-- SDK retries x3
           |-- HTTP client retries x3 --> API
3 x 3 x 3 = 27 calls on an API that is already struggling
```
*Backoff with jitter spreads retries out instead of syncing them.*

## How It Works
- **Exponential backoff:** wait longer each time (1 s, 2 s, 4 s).
- **Jitter:** randomise the wait so clients do not retry in sync.
- **Cap attempts** (2-3) and total time; respect `Retry-After`.
- Retry only retryable errors (429, 5xx, timeouts), in one layer only, and use idempotency keys for side effects.

## Example
```python
import random
def backoff(attempt, base=1.0, cap=20.0):
    return random.uniform(0, min(cap, base * 2 ** attempt))  # full jitter
```
- Each wait is random up to a growing ceiling, so clients spread out.

## Watch Out
- Retrying in the SDK, HTTP client and queue worker at once.
- Retrying non-idempotent tool actions, like sending an email.

## Key Takeaways
- Retries help with blips and hurt during outages.
- Backoff plus jitter, a cap, and one retry layer.
- Pair retries with circuit breakers and a fallback.

## Remember
Retries help with blips and hurt during outages, so bound them.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [AWS Architecture Blog: Exponential Backoff and Jitter (call-count graphs)](https://aws.amazon.com/blogs/architecture/exponential-backoff-and-jitter/) · credit: Marc Brooker / AWS
