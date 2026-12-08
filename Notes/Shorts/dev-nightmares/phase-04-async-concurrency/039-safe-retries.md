# The Retry Created Duplicate Orders

- **Series:** Dev Nightmares → Phase 4 — Async Programming & Concurrency (#39)
- **Why it matters:** Retries fix transient failures but duplicate side effects unless the operation is safe to repeat.

## Overview
Retries fix transient failures, but a timeout does not mean the operation failed. Retrying a non-idempotent call runs it twice.

## Diagram
```text
 Client --- create order ------> Server   order created
 Client <--X-- response lost --- Server   client sees a timeout
 Client --- retry -------------> Server
        without a key: second order created
        with the same key: first result returned
```
*The timeout hid a success, so the retry duplicates the work unless a key guards it.*

## How It Works
- The server may have finished the work and only the response was lost.
- Retry only idempotent operations, or ones protected by an idempotency key.
- Retry only transient errors (timeouts, 502, 503, 429), not 400s.

## Example
```js
// unsafe alone:
retry(() => createOrder(data));
// safe: same key on every attempt
retry(() => createOrder(data, { idempotencyKey }));
```
- The server recognises the repeated key and returns the first result.

## Watch Out
- A timeout is not proof of failure.
- Retrying a 400 just repeats a bad request.

## Key Takeaways
- A timeout can hide a success.
- Retry only what is idempotent or keyed.
- Retry transient errors, not client errors.

## Remember
A timeout is not a failure, so retry only what is safe to repeat.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Making retries safe with idempotent APIs](https://aws.amazon.com/builders-library/making-retries-safe-with-idempotent-apis/) · credit: Amazon Builders' Library
- [Timeouts, retries, and backoff with jitter](https://aws.amazon.com/builders-library/timeouts-retries-and-backoff-with-jitter) · credit: Amazon Builders' Library
