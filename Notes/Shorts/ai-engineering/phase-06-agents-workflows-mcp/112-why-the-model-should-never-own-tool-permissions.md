# Why the Model Should Never Own Tool Permissions

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#112)
- **Why it matters:** If the model decides what it is allowed to do, anyone who can influence the model can escalate access.

## Overview
"Do not delete records" in a system prompt is a request, not a control. Prompt injection, a clever user, or text inside a retrieved document can override it. Permissions must be enforced in code.

## Diagram
```text
 model --> tool call --> [ permission check in code ]
 user identity & roles --^      |            |
 (from auth session)        allowed       denied
                               v            v
                         execute tool   "Error: not permitted"
                         (log user, tool, args)
```
*The check uses the user's identity, not model output.*

## How It Works
- Authorization comes from the authenticated user, never from prompt text or model-supplied IDs or roles.
- Check on every call, right before execution.
- Give tools least privilege: read-only credentials, scoped tokens, row-level filters.
- Require human approval for risky actions.

## Example
```python
def execute(tool, args, user):
    if tool not in user.allowed_tools:
        return "Error: not permitted."
    if tool == "get_doc" and not can_read(user, args["doc_id"]):
        return "Error: document not accessible."
    return TOOLS[tool](**args)
```
An intern asking for the salary file is denied, whatever the model says.

## Watch Out
- Use the end user's identity, not one powerful service account.
- Assume prompt injection will happen; make sure it can do no more than the user could.

## Key Takeaways
- Prompts are requests; code enforces permissions.
- Check identity and scope on every call.
- Least privilege limits the damage of any injection.

## Remember
Prompts are not permissions: enforce least privilege per call, outside the model.
