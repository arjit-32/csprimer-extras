# What Should an AI Audit Log Actually Record?

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#145)
- **Why it matters:** Too little logging blocks investigations; too much creates a privacy risk. You need to choose events deliberately.

## Overview
Teams either log nothing useful or dump raw prompts everywhere, and neither answers an incident question safely. Log decisions and actions with enough identifiers to reconstruct context, and store sensitive content by reference or redacted.

## How It Works
- **Identity:** user ID, tenant, session, trace ID, source IP or client.
- **Request:** timestamp, redacted or hashed input, prompt template and version.
- **Retrieval:** IDs and versions of documents retrieved, and any filtered out by access control.
- **Model:** provider, model name and version, key parameters, guardrail verdicts.
- **Actions and output:** each tool call with argument summary, authorization decision, approver, result status; response ID or hash, validation outcome, user feedback or overrides.

## Example
Event types as a checklist. Output: the eight names, one per line. Each event carries identity, trace ID, timestamp and references; denials and approvals matter most.

```python
AUDIT_EVENTS = [
  "request_received", "docs_retrieved", "docs_denied_by_acl",
  "guardrail_blocked", "tool_call_allowed", "tool_call_denied",
  "human_approved", "response_returned",
]
for e in AUDIT_EVENTS:
    print(e)
```

## Watch Out
- Log denials and approvals, not just successes; they are the security signal.
- Version prompts and models so you can say exactly which configuration produced an output.
- Store raw content separately with shorter retention and stricter access, linked by ID.
- Common mistake: logging full prompts with PII in the audit log itself.

## Remember
Log who, what, which data, which model and what outcome, with sensitive content kept by reference.

## Script Overview
- **Hook:** "Log nothing and you are blind. Log everything and you leak. What is the middle?"
  - Show: Face-to-camera, then two text labels: 'nothing' and 'everything'.
- **Point 1:** "Record identity: user, tenant, session and trace ID."
  - Show: Text overlay list under 'Identity'.
- **Point 2:** "Record retrieval and model details: document IDs, denied documents, model and prompt version."
  - Show: Text overlay list under 'Retrieval and model'.
- **Point 3:** "Record actions: tool calls, authorization decisions, approvers and outcomes."
  - Show: Text overlay list under 'Actions'.
- **Example:** "Eight event names cover a request from arrival to response."
  - Show: The Python list of AUDIT_EVENTS, highlighting the denied and approved ones.
- **Takeaway:** "Log who, what, which data, which model and what outcome, with content by reference."
  - Show: Face-to-camera with the Remember line as a text overlay.
