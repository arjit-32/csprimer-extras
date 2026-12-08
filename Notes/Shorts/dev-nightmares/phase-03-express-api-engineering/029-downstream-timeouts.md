# My API Hung Because One Dependency Hung

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#29)
- **Why it matters:** Calls without timeouts let one slow dependency tie up your whole service.

## Overview
Without timeouts, one slow dependency leaves every request waiting. Requests, sockets, and memory pile up until your own API stops responding too.

## Diagram
```text
 no timeout                         AbortSignal.timeout(2000)

 req 1 --> payments (hangs)         req 1 --> payments --> 2s: abort
 req 2 --> payments (hangs)                  --> 504 or fallback
 req 3 --> payments (hangs)         sockets and memory stay bounded
   ...
 pool full, memory grows, health checks fail: your API is down
```
*A slow dependency becomes your outage unless every call has a deadline.*

## How It Works
- Many HTTP clients wait a very long time by default; Node's built-in `fetch` defaults are measured in minutes, not seconds.
- `AbortSignal.timeout(2000)` aborts and rejects after 2 seconds.
- Catch the error and return a clear 504 or a fallback.
- Pair timeouts with limited retries.

## Example
```js
const res = await fetch("https://payments.internal/charge", {
  method: "POST",
  signal: AbortSignal.timeout(2000),   // abort after 2s
});
```
- Without the signal, the call may wait far longer than any user will.

## Watch Out
- One slow payment or email provider can cascade: requests queue up, the pool is exhausted, health checks fail.
- Set an explicit timeout on every outbound call.

## Key Takeaways
- A slow dependency becomes your outage.
- Every outbound call needs a deadline.
- Fail fast with a 504 or a fallback.

## Remember
Every outbound call needs a timeout, so fail fast.
