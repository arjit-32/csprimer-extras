# The API Returned 200 After Failing

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#24)
- **Why it matters:** Status codes drive clients, retries, caches, and monitoring; a failed request marked 200 hides failures from all of them.

## Overview
`res.json(...)` sends status 200 unless you set otherwise. A failure sent with 200 looks like success to clients, load balancers, monitoring, and retry logic.

## How It Works
- Clients and tooling read the status code first, not the body.
- Monitoring counts a 200 as success, so alerts never fire.
- Use 400 for bad input, 401/403 for auth, 404 for missing, 5xx for your own faults.
- Send a safe message, not the stack trace.

## Example
```js
// bad
catch (e) { res.json({ error: "failed" }); }          // 200

// good
catch (e) { res.status(500).json({ error: "Internal error" }); }
```
- Only the second marks the response as failed.

## Watch Out
- Silent failures, no alerts, and frontends assuming `response.ok`.
- Leaking `err.stack` exposes internals.

## Key Takeaways
- The status code is part of the API contract.
- A 200 with an error body hides failures from monitoring and retries.
- Pick the right 4xx or 5xx and return a safe message.

## Remember
Status codes are part of the API contract, so never return 200 for a failure.
