# Tool Calling Is Not the Same as Executing a Tool

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#58)
- **Why it matters:** Treating the model's tool request as a trusted command is a direct path to security incidents.

## Overview
A tool call is text the model produced. Its arguments can be wrong, invented, or steered by prompt injection. Picture an intern filling in a request form: your code is the manager who checks it before approving.

## Diagram
```text
model: call get_leave_balance(employee_id=7)   (untrusted)
   |
   v
 gate: 1 tool in allowlist?  2 args valid?
       3 real user allowed to see record 7?  4 risky? ask a human
   | pass                       | fail -> error result, logged
   v
 execute
```
*Every requested call passes your checks first.*

## How It Works
- Allowlist tool names and validate arguments against the schema and business rules.
- Authorise with the real user's identity, not the model's say-so.
- Least privilege: read-only tools by default, scoped credentials.
- Human confirmation for risky actions (delete, pay, send). Log every call.

## Example
```python
def execute(user, name, args):
    if name not in ALLOWED: raise PermissionError("unknown tool")
    emp = int(args["employee_id"])
    if emp != user.employee_id and not user.is_hr:
        raise PermissionError("not your record")
    return get_leave_balance(emp)
```

## Watch Out
- Never pass model output into SQL, shell or file paths unsafely.
- A powerful service account behind every tool defeats all of this.

## Key Takeaways
- A tool call is a request from an untrusted party.
- Validate and authorise as the real user.
- Gate writes and risky actions.

## Remember
Validate and authorise before you execute.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [OWASP AI Agent Security Cheat Sheet: tool and action controls](https://cheatsheetseries.owasp.org/cheatsheets/AI_Agent_Security_Cheat_Sheet.html) · credit: OWASP
- [OWASP: Excessive Agency](https://genai.owasp.org/llm2026/llm032026-excessive-agency/) · credit: OWASP GenAI Security Project
