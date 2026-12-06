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
- **Misconception:** If a request failed, retrying it is always safe.
- **Reality:** The server may have completed the work and the response was lost.
- Only retry operations that are idempotent or protected with an idempotency key.
- Only retry transient errors (timeouts, 502/503/429), not 400s.

## Example
```js
async function retry(fn, tries = 3) {
  for (let i = 0; i < tries; i++) {
    try { return await fn(); }
    catch (e) { if (i === tries - 1) throw e; }
  }
}
// unsafe alone: retry(() => createOrder(data))
// safe:        retry(() => createOrder(data, { idempotencyKey }))
```
With the same key on every attempt, the server recognises the repeat and returns the first result.

## Watch Out
- Well-intentioned retry logic causes duplicate orders, charges and emails.
- A timeout is not proof of failure.
- Retrying 400s just repeats a bad request.

## Remember
A timeout is not a failure, so retry only what is safe to repeat.

## Script Overview
- **Hook:** "The retry logic created two orders. How?"
  - Show: Face to camera, overlay: 'Orders: 2'.
- **Point 1:** "A timeout doesn't mean failure; the response may just be lost."
  - Show: Diagram: the lost-response arrow with an X.
- **Point 2:** "Retrying a non-idempotent call runs it twice."
  - Show: Diagram: the 'without a key' line.
- **Point 3:** "Retry only transient errors, and send an idempotency key."
  - Show: Text overlay: '502, 503, 429 yes; 400 no'.
- **Example:** "The same retry wrapper, unsafe versus with an idempotency key."
  - Show: The two comment lines in the Example code block.
- **Takeaway:** "A timeout is not a failure. Retry only what is safe to repeat."
  - Show: Remember line as text overlay.
