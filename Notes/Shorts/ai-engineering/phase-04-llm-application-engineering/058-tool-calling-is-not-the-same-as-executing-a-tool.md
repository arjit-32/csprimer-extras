# Tool Calling Is Not the Same as Executing a Tool

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#58)
- **Why it matters:** Treating the model's tool request as a trusted command is a direct path to security incidents.

## Overview
The model only emits text that looks like a call, and its arguments can be wrong, invented or steered by prompt injection. Without a gate, user text can effectively drive your backend. Picture the model as an intern filling in a request form; your code is the manager who checks it and decides whether to approve.

## Diagram
```text
model: "call get_leave_balance(employee_id=7)"   (untrusted request)
   |
   v
+--------------------------------------------------+
| your gate                                        |
|  1. tool name in allowlist?                      |
|  2. args match schema and business rules?        |
|  3. real user allowed to see record 7?           |
|  4. risky action? ask a human first              |
+------------------------+-------------------------+
                 pass    |    fail --> error result, logged
                         v
                   execute the tool
```
*Every model-requested call passes your checks before anything runs.*

## How It Works
- Validate the tool name against an allowlist.
- Validate arguments against the schema, then against business rules.
- Authorise using the real user's identity and permissions, not the model's say-so.
- Use least privilege: read-only tools by default, scoped credentials.
- Require human confirmation for risky actions (delete, pay, send).
- Limit rate, size and side effects; log every call with its arguments.

## Example
```python
ALLOWED = {"get_leave_balance"}

def execute(user, name, args):
    if name not in ALLOWED:
        raise PermissionError("unknown tool")
    emp = int(args["employee_id"])
    if emp != user.employee_id and not user.is_hr:
        raise PermissionError("not your record")
    return get_leave_balance(emp)
```
The allowlist stops invented tools, and the ownership check uses the logged-in user, not what the model asked for. The model could be tricked into requesting someone else's record; this check is what stops it.

## Watch Out
- Treat tool arguments as untrusted user input; never pass model output into SQL, shell or file paths unsafely.
- Separate read tools from write tools, and gate write tools.
- Audit logs matter for compliance.
- Common mistake: the tool runs with a powerful service account regardless of who asked.

## Remember
A tool call is a request from an untrusted party, so validate and authorise it before executing.

## Script Overview
- **Hook:** "The model asked to read someone else's record. Do you run it?"
  - Show: face-to-camera with the request as text overlay.
- **Point 1:** "The model emits text that looks like a call; arguments can be wrong or injected."
  - Show: the Diagram's top line labelled untrusted.
- **Point 2:** "Check an allowlist, validate arguments, and authorise as the real user."
  - Show: the Diagram's gate, steps one to three.
- **Point 3:** "Use least privilege and human confirmation for risky actions."
  - Show: the Diagram's step four.
- **Example:** "An executor rejects unknown tools and records the user does not own."
  - Show: the code block, highlighting the two PermissionError lines.
- **Takeaway:** "Calling is a request; executing is your decision."
  - Show: face-to-camera with the Remember line overlaid.
