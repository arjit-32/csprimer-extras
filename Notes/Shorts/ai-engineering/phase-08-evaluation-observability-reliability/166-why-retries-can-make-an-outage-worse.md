# Why Retries Can Make an Outage Worse

- **Series:** AI Engineering → Phase 8: LLM Evaluation, Observability & Reliability (#166)
- **Why it matters:** Naive retries multiply load on an already struggling API and can turn a blip into a full outage.

## Overview
Transient failures (429, 503, timeouts) are common with LLM APIs, so retrying is reasonable. But if every client retries immediately, a slow service gets more traffic exactly when it can least handle it, like a crowd retrying at a shop door. Layers amplify it: three layers each retrying 3 times turn one user action into 3 x 3 x 3 = 27 calls.

## Diagram
```text
one user action
   |-- app layer retries x3
         |-- SDK retries x3
               |-- HTTP client retries x3 --> API

   3 x 3 x 3 = 27 calls hitting an API that is already struggling

backoff + jitter:  wait 0-1 s, 0-2 s, 0-4 s ... (random, so
clients spread out instead of retrying in sync)
```
*Stacked retry layers multiply load; backoff with jitter spreads it out.*

## How It Works
- **Exponential backoff:** wait longer after each failure, e.g. 1 s, 2 s, 4 s.
- **Jitter:** add randomness so thousands of clients do not retry in sync.
- **Cap attempts** (2-3) and total time, and respect `Retry-After` headers.
- **Retry budget:** allow retries only as a small fraction of traffic (e.g. 10%).
- Retry only retryable errors (429, 5xx, timeouts), not 400-style or content-policy rejections, and retry in one layer only.
- Use idempotency keys when retries can duplicate side effects (emails, tickets via tools), and combine with circuit breakers (#167) and a fallback.

## Example
```python
import random

def backoff(attempt, base=1.0, cap=20.0):
    return random.uniform(0, min(cap, base * 2 ** attempt))  # "full jitter"

print([round(backoff(a), 1) <= 2 ** a for a in range(4)])
```
Output: `[True, True, True, True]`. Each wait is random up to a growing ceiling, so clients spread out instead of stampeding.

## Watch Out
- Retrying inside the SDK, the HTTP client and the queue worker at once.
- Retrying non-idempotent tool actions.
- Long timeouts with retries tie up connections and threads.
- Each retry is a paid call and adds latency, so bound the total timeout.

## Remember
Retries help with blips and hurt during outages, so bound them.

## Script Overview
- **Hook:** "The API hiccuped, then your own retry logic turned it into a full outage."
  - Show: Face-to-camera, then a text overlay of a graph of traffic spiking.
- **Point 1:** "Immediate retries from everyone add load when the service is weakest."
  - Show: Text overlay: crowd at a shop door.
- **Point 2:** "Layered retries multiply: three layers of three retries is 27 calls."
  - Show: The diagram's top half, with 27 highlighted.
- **Point 3:** "Use backoff, jitter, capped attempts and a retry budget, in one layer only."
  - Show: The diagram's bottom lines.
- **Example:** "Full-jitter backoff picks a random wait up to a doubling ceiling."
  - Show: The Example code block and its output, four True values.
- **Takeaway:** "Retries help with blips and hurt during outages, so bound them."
  - Show: Face-to-camera with the Remember line as a text overlay.
