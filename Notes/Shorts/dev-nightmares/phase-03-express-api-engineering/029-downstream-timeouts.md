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
- **Misconception:** if a downstream service is slow, my request will eventually fail by itself.
- **Reality:** many HTTP clients wait a very long time by default; Node's built-in `fetch` doesn't enforce a short deadline.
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
Without the signal, the call may wait far longer than any user will.

## Watch Out
- One slow payment or email provider can cascade: requests queue up, the connection pool is exhausted, health checks fail.
- Set an explicit timeout on every outbound call.

## Remember
Every outbound call needs a timeout, so fail fast.

## Script Overview
- **Hook:** "Your service was healthy, but one slow dependency took it down."
  - Show: Face-to-camera, then the Diagram left side.
- **Point 1:** "Many clients wait very long by default, so slow calls pile up."
  - Show: The Diagram, left column growing.
- **Point 2:** "`AbortSignal.timeout` aborts the call after a fixed time."
  - Show: Code: the `fetch` with `signal: AbortSignal.timeout(2000)`.
- **Point 3:** "Catch the error, then return a 504 or a fallback, with limited retries."
  - Show: The Diagram, right column.
- **Example:** "The payments call now gives up after two seconds."
  - Show: The Example code block in an editor.
- **Takeaway:** "Every outbound call needs a timeout, so fail fast."
  - Show: Face-to-camera with the Remember line as text.
