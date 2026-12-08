# SIGTERM Didn't Stop My App

- **Series:** Dev Nightmares → Phase 9 — Production Engineering & System Design (#81)
- **Why it matters:** Without graceful shutdown, every deploy drops in-flight requests and can corrupt work.

## Overview
On deploy or scale-down, the platform asks your app to stop with `SIGTERM`. Without a graceful shutdown handler, every deploy drops in-flight requests and can lose half-finished work.

## Diagram
```text
time -->
|-- running --|SIGTERM|--- grace period (e.g. 30 s) ---|SIGKILL|
                  +-- stop accepting, finish requests,
                      close DB, exit  <-- before SIGKILL
```
*Finish your cleanup before the grace period ends, or SIGKILL ends it for you.*

## How It Works
- Docker and Kubernetes send `SIGTERM`, wait a grace period (30 seconds by default in Kubernetes, 10 in Docker), then send `SIGKILL`, which can't be handled.
- With no handler, Node exits immediately and in-flight requests are dropped.
- Graceful shutdown: `server.close()` to stop new connections, let requests finish, close DB pools, exit.
- In Docker, `CMD npm start` or a shell wrapper may swallow the signal; run `node server.js` directly in exec form.

## Example
```js
process.on('SIGTERM', () => {
  server.close(async () => { await db.end(); process.exit(0); });
  setTimeout(() => process.exit(1), 10000).unref(); // hard stop
});
```
- The timer is a safety net for stuck requests.

## Watch Out
- Users see errors on every deploy and in-progress writes get lost.
- Keep the hard-stop timeout under the platform's grace period.

## Key Takeaways
- Platforms send SIGTERM first, SIGKILL after a grace period.
- Stop new work, finish current work, then exit.
- Make sure the signal actually reaches your Node process.

## Remember
Handle SIGTERM: stop new work, finish current work, then exit.
