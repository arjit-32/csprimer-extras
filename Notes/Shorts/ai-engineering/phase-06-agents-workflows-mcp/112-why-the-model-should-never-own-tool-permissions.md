# Why the Model Should Never Own Tool Permissions

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#112)
- **Why it matters:** If the model decides what it is allowed to do, anyone who can influence the model can escalate access.

## Overview
A system prompt saying "do not delete records" is a request, not a control; prompt injection or a clever user can override it. Retrieved documents and tool results can also contain instructions the model might follow. If the model decides what it may do, anyone who can influence the model can escalate access.

## Diagram
```text
 prompt says "don't delete"     <-- a request, not a control

 model --> tool call --> +------------------------+
                         | permission check (code)|
 user identity & roles ->| allowed_tools? can_read?|
 (from auth session)     +-----------+------------+
                                     |
                      allowed        |        denied
                         v           |           v
                   execute tool      |    "Error: not permitted"
                                     v
                             log user, tool, args
```
*The permission check runs in code, using the user's identity, not model output.*

## How It Works
- Authorization comes from the authenticated user's identity and roles, not from model output or prompt text.
- Pass user context to the tool executor server-side; never let the model supply user IDs or roles as arguments.
- Check permission on every tool call, immediately before execution.
- Give tools least privilege: read-only credentials, scoped tokens, row-level filters.
- Expose only the tools this user may use, but still re-check at execution.
- Require approval for risky actions (see #120).

## Example
```python
def execute(tool, args, user):
    if tool not in user.allowed_tools:       # decided by code, not the model
        return "Error: not permitted."
    if tool == "get_doc" and not can_read(user, args["doc_id"]):
        return "Error: document not accessible."
    return TOOLS[tool](**args)
```
An intern asking for the salary file is denied here, whatever the model says or the document text tries to make it do.

## Watch Out
- Use the end user's identity (or a scoped delegation), not one powerful service account.
- Apply permission filters in the data layer so retrieval cannot leak restricted docs.
- Log every allowed and denied call with user, tool and arguments.
- Assume prompt injection will happen; ensure it cannot do more than the user could already do.
- Common mistake: putting "only do X" in the system prompt and calling it security.

## Remember
Prompts are not permissions: enforce least privilege per call, outside the model.

## Script Overview
- **Hook:** "Your system prompt says 'do not delete records'. Is that actually security?"
  - Show: Face to camera, then the prompt line as a text overlay.
- **Point 1:** "A prompt is a request, and injection or a clever user can override it."
  - Show: The top line of the Diagram.
- **Point 2:** "Authorization comes from the user's identity and roles, checked in code on every call."
  - Show: The Diagram's permission check box.
- **Point 3:** "Give tools least privilege, and log every allowed and denied call."
  - Show: Text overlay: scoped tokens, read-only credentials, audit log.
- **Example:** "An intern asking for the salary file is denied, whatever the model or document says."
  - Show: The execute() code block, highlighting can_read.
- **Takeaway:** "Prompts are not permissions: enforce least privilege per call, outside the model."
  - Show: Face to camera with the line as a text overlay.
