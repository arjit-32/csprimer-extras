# Why AI Applications Need an Audit Trail

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#144)
- **Why it matters:** When an AI system does something wrong you must be able to reconstruct who asked, what it saw and what it did.

## Overview
LLM behavior is non-deterministic and spans retrieval, prompts, tools and decisions. An audit trail answers "who did what, when, with which data, and was it allowed?" Without one you cannot explain an incident or prove compliance.

## How It Works
- Unlike debug logs, it is append-only, tamper-evident and kept on purpose, like a flight recorder.
- Every event shares a request or trace ID, so you can replay an incident end to end.
- Store references (IDs, hashes) to sensitive content, not raw PII.
- Restrict who can read or alter it, and set retention to match legal needs.

## Example
```python
import json, time, uuid

def audit(actor, action, resource, outcome):
    print(json.dumps({"id": str(uuid.uuid4()), "ts": time.time(),
        "actor": actor, "action": action,
        "resource": resource, "outcome": outcome}))

audit("user:42", "tool:get_invoice", "invoice:991", "allowed")
```
- In production, write to an append-only store, not stdout.

## Watch Out
- Debug logs rotate in days and can be edited. Ship audit events to a separate, locked-down store.
- Balance detail against privacy: log references, not raw sensitive text.

## Key Takeaways
- An audit trail is evidence, not debug output.
- One trace ID ties the whole request together.
- Log references, not raw content.

## Remember
An audit trail is the flight recorder that lets you prove who did what and whether it was allowed.
