# The API Returned 200 After Failing

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#24)
- **Why it matters:** Status codes drive clients, retries, caches, and monitoring; a failed request marked 200 hides failures from all of them.

## Overview
`res.json(...)` sends status 200 unless you set otherwise. A failure sent with 200 looks like success to clients, load balancers, monitoring, and retry logic.

## How It Works
- **Misconception:** if the body contains an error message, the status code doesn't matter.
- **Reality:** clients and tooling read the status code first.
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
Only the second marks the response as failed.

## Watch Out
- Silent failures, no alerts, clients caching error responses, and frontends assuming `response.ok`.
- Leaking `err.stack` exposes internals.

## Remember
Status codes are part of the API contract, so never return 200 for a failure.

## Script Overview
- **Hook:** "Your API failed and told the client everything was fine with a 200."
  - Show: Terminal: `curl -i` showing `200 OK` and an error body.
- **Point 1:** "Clients, caches and retries read the status code before the body."
  - Show: Text overlay: status code, then body.
- **Point 2:** "Monitoring counts a 200 as success, so no alert ever fires."
  - Show: Text overlay of a flat error-rate graph at zero.
- **Point 3:** "Use 400, 401, 403, 404 and 5xx, with a safe message and no stack trace."
  - Show: Text overlay listing the codes and their meanings.
- **Example:** "Only the second catch block marks the response as failed."
  - Show: The Example code block, bad then good.
- **Takeaway:** "Status codes are part of the API contract, so never return 200 for a failure."
  - Show: Face-to-camera with the Remember line as text.
