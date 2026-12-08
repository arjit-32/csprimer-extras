# Enforce Permissions at the Moment of Execution

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#139)
- **Why it matters:** Checking access at login or in the prompt is not enough; the check must happen right where data is read or an action runs.

## Overview
Check permissions at the last door before the action, not the front door of the building. Checking only at session start, or trusting the model to refuse, leaves permissions stale, bypassed by injection, or skipped by an unexpected call order (a time-of-check to time-of-use gap).

## Diagram
```text
MODEL --tool call (a request)--> EXECUTOR
                                 1 load real user (session)
                                 2 load real resource (DB)
                                 3 policy check
                        deny |            | allow
          {"error":"forbidden"} + audit    run tool + audit
```
*One choke point checks policy on every call, at that moment.*

## How It Works
- The model proposes a tool call; it is only a request.
- The executor takes identity from the session, not from arguments.
- It evaluates policy for (user, action, resource, context) right now. Deny returns an error and an audit event.
- Re-check on every call: roles, tenant status and ownership can change mid-session.

## Example
```python
def execute(session, tool, args):
    resource = load_resource(tool, args)
    if not policy.allows(session.user, tool, resource):
        audit("DENY", session.user, tool, args)
        return {"error": "forbidden"}
    audit("ALLOW", session.user, tool, args)
    return TOOLS[tool](**args)
```
- One choke point means a new tool cannot forget the check.

## Watch Out
- Authorize against the real resource loaded from the database, not fields the model supplied.
- Route all tools through one executor, and cache policy results only with short TTLs.

## Key Takeaways
- The model proposes; code decides.
- Check on every call, not once per session.
- One choke point beats per-tool checks.

## Remember
Authorize every tool call at execution time, against the real user and the real resource.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [OWASP Authorization Patterns Cheat Sheet (policy enforcement vs decision points)](https://cheatsheetseries.owasp.org/cheatsheets/Authorization_Patterns_Cheat_Sheet.html) · credit: OWASP Cheat Sheet Series
- [AWS Prescriptive Guidance: distributed PDP with PEPs on APIs](https://docs.aws.amazon.com/prescriptive-guidance/latest/saas-multitenant-api-access-authorization/distributed-pdp.html) · credit: AWS
