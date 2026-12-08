# What Should an AI Audit Log Actually Record?

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#145)
- **Why it matters:** Too little logging blocks investigations; too much creates a privacy risk. You need to choose events deliberately.

## Overview
Teams either log nothing useful or dump raw prompts everywhere. Log decisions and actions with enough identifiers to reconstruct context, and keep sensitive content by reference or redacted.

## How It Works
- Identity: user ID, tenant, session, trace ID.
- Request and retrieval: timestamp, redacted or hashed input, prompt template version, IDs of documents retrieved and of those filtered out by access control.
- Model: provider, model name and version, key parameters, guardrail verdicts.
- Actions: each tool call with argument summary, authorization decision, approver and result.

## Example
```python
AUDIT_EVENTS = [
  "request_received", "docs_retrieved", "docs_denied_by_acl",
  "guardrail_blocked", "tool_call_allowed", "tool_call_denied",
  "human_approved", "response_returned",
]
```
- Each event carries identity, trace ID, timestamp and references.
- Denials and approvals are the security signal.

## Watch Out
- Version prompts and models so you can say which configuration produced an output.
- Never log full prompts with PII in the audit log. Keep raw content separately, with shorter retention, linked by ID.

## Key Takeaways
- Log decisions: who, what, which data, which model, what outcome.
- Log denials, not just successes.
- Raw content stays by reference.

## Remember
Log who, what, which data, which model and what outcome, with sensitive content kept by reference.
