# Enforce Permissions at the Moment of Execution

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#139)
- **Why it matters:** Checking access at login or in the prompt is not enough; the check must happen right where data is read or an action runs.

## Overview
Check permissions at the last door before the action, not the front door of the building. Checking only at session start, or trusting the model to refuse, leaves permissions stale, bypassed by injection, or skipped by a tool called in an unexpected order (a time-of-check to time-of-use gap).

## Diagram
```text
   proposal                       real identity
+-----------+                     from the session
|   MODEL   |--- tool call -->+---------------+
+-----------+   (a request)   |   EXECUTOR    |
                              | 1 load user   |
                              | 2 load resource|
                              | 3 policy check |
                              +---+-------+---+
                          deny    |       |   allow
                                  v       v
                      {"error":"forbidden"}   run tool
                      + audit DENY            + audit ALLOW
```
*One choke point checks policy on every call, at that moment.*

## How It Works
- The model proposes a tool call; it is only a request.
- Your executor loads the real identity from the session, not from arguments.
- It evaluates policy for (user, action, resource, context) at that moment.
- On deny it returns an error to the model and writes an audit event; on allow it executes.
- Re-check on every call, since roles, tenant status or resource ownership can change mid-session.

## Example
Output: forbidden calls return an error and an audit record, regardless of what the model said. `policy`, `audit`, `TOOLS` and `load_resource` are your own helpers.

```python
def execute(session, tool, args):
    resource = load_resource(tool, args)
    if not policy.allows(session.user, tool, resource):
        audit("DENY", session.user, tool, args)
        return {"error": "forbidden"}
    audit("ALLOW", session.user, tool, args)
    return TOOLS[tool](**args)
```

One choke point means you cannot forget a check in a new tool.

## Watch Out
- Route all tools through one executor so checks are not optional per tool.
- Authorize against the real resource loaded from the DB, not fields the model supplied.
- Keep policy checks low latency; cache carefully with short TTLs.
- Common mistake: checking permissions only in the prompt-building step.

## Remember
Authorize every tool call at execution time, against the real user and the real resource.

## Script Overview
- **Hook:** "Checking permissions at login is not enough. Why?"
  - Show: Face-to-camera, then a text overlay: 'check at the last door'.
- **Point 1:** "The model's tool call is only a request, never an authorization."
  - Show: The Diagram, highlighting the MODEL box and arrow.
- **Point 2:** "The executor loads the real identity and resource, then evaluates policy right then."
  - Show: The Diagram, highlighting the three executor steps.
- **Point 3:** "Deny returns an error and an audit record; allow runs and logs."
  - Show: The Diagram, tracing both branches at the bottom.
- **Example:** "One execute function is the choke point, so no tool skips the check."
  - Show: The Python code block, highlighting policy.allows.
- **Takeaway:** "Authorize every tool call at execution time, against the real user and resource."
  - Show: Face-to-camera with the Remember line as a text overlay.
