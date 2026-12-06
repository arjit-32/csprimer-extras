# SIGTERM Didn't Stop My App

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#81)
- **Why it matters:** Without graceful shutdown, every deploy drops in-flight requests and can corrupt work.

## Overview
On deploy or scale-down, the platform asks your app to stop with `SIGTERM`. Without a graceful shutdown handler, every deploy drops in-flight requests and can lose half-finished work.

## Diagram
```text
time -->
|-- running --|SIGTERM|---- grace period (e.g. 30 s) ----|SIGKILL|
                  |                                           |
                  +-- stop accepting, finish requests,        |
                      close DB, exit(0)  <-- must finish -----+
 no handler: process dies at SIGTERM, in-flight requests dropped
```
*Finish your cleanup before the grace period ends, or SIGKILL ends it for you.*

## How It Works
- Misconception: when the platform stops my app, it just exits cleanly.
- Docker and Kubernetes send `SIGTERM`, wait a grace period (Kubernetes default 30 seconds), then send unhandleable `SIGKILL`.
- With no handler, Node terminates immediately, dropping in-flight requests.
- Graceful shutdown: stop accepting connections (`server.close()`), let in-flight requests finish, close DB pools and queues, exit.
- In Docker, `CMD npm start` or a shell script may swallow the signal; use exec form `node server.js`.
- `server.close()` also waits for keep-alive connections; Node 19+ closes idle ones on `close()`, and `server.closeIdleConnections()` exists in newer versions.

## Example
```js
process.on('SIGTERM', () => {
  server.close(async () => {
    await db.end();
    process.exit(0);
  });
  setTimeout(() => process.exit(1), 10000).unref(); // hard stop
});
```
Stop new connections, close the DB once requests finish, then exit; the timer is a safety net for stuck requests.

## Watch Out
- Users see errors on every deploy and in-progress jobs or writes get lost.
- Keep the hard-stop timeout under the platform's grace period.

## Remember
Handle SIGTERM: stop new work, finish current work, then exit.

## Script Overview
- **Hook:** "Every deploy was dropping requests, and we didn't know why."
  - Show: Face-to-camera with a terminal showing errors during a deploy.
- **Point 1:** "The platform sends SIGTERM, waits a grace period, then sends SIGKILL."
  - Show: The Diagram: the timeline from SIGTERM to SIGKILL.
- **Point 2:** "Ignore SIGTERM and in-flight requests die midway."
  - Show: Diagram: highlight the "no handler" line at the bottom.
- **Point 3:** "Stop accepting connections, finish the work, close the database, then exit."
  - Show: Diagram: highlight the cleanup steps inside the grace period.
- **Example:** "A `process.on('SIGTERM')` handler with a hard-stop timer."
  - Show: The code block in Example; highlight `server.close` and the `setTimeout`.
- **Takeaway:** "Shut down like leaving a conversation: finish, then go."
  - Show: Face-to-camera with the Remember line as a text overlay.
