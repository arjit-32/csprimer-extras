# Why AI Applications Need an Audit Trail

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#144)
- **Why it matters:** When an AI system does something wrong you must be able to reconstruct who asked, what it saw and what it did.

## Overview
LLM behavior is non-deterministic and spans retrieval, prompts, tools and decisions. An audit trail answers "who did what, when, with which data, and was it allowed?" Without one you cannot explain an incident, prove compliance or learn from failures.

## How It Works
- Unlike debug logs, it is append-only, tamper-evident and kept on purpose, like a flight recorder.
- Record security-relevant events with a shared request or trace ID linking every step.
- Restrict who can read or alter the logs.
- Store references (IDs, hashes) to sensitive content rather than raw PII where possible.
- Set retention to match legal and business needs, delete on schedule, and keep logs searchable (for example "which users' data did tool X touch last week?").

## Example
Output: one JSON line with id, timestamp, actor, action, resource and outcome. In production, write to an append-only store, not stdout.

```python
import json, time, uuid

def audit(actor, action, resource, outcome):
    print(json.dumps({"id": str(uuid.uuid4()), "ts": time.time(),
        "actor": actor, "action": action,
        "resource": resource, "outcome": outcome}))

audit("user:42", "tool:get_invoice", "invoice:991", "allowed")
```

## Watch Out
- Ship audit events to a separate, locked-down store, not just app logs.
- Correlate with trace IDs so you can replay an incident end to end.
- Balance detail against privacy: log references, not raw sensitive text.
- Common mistake: relying on debug logs that rotate in days and can be edited.

## Remember
An audit trail is the flight recorder that lets you prove who did what and whether it was allowed.

## Script Overview
- **Hook:** "After an AI incident, can you prove who did what and whether it was allowed?"
  - Show: Face-to-camera, then a text overlay: 'who, what, when, allowed?'.
- **Point 1:** "An audit trail is append-only and tamper-evident, like a flight recorder."
  - Show: Text overlay: 'flight recorder' with an append-only log sketch.
- **Point 2:** "Link every step with a shared trace ID, and store references instead of raw PII."
  - Show: Text overlay: trace ID -> request, retrieval, tool call.
- **Point 3:** "Restrict who can read it, set retention, and keep it searchable."
  - Show: Text overlay: access, retention, search.
- **Example:** "One JSON line records actor, action, resource and outcome."
  - Show: The Python code block and its printed JSON line.
- **Takeaway:** "An audit trail is the flight recorder that proves who did what."
  - Show: Face-to-camera with the Remember line as a text overlay.
