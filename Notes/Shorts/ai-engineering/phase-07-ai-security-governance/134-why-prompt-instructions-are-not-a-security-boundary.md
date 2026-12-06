# Why Prompt Instructions Are Not a Security Boundary

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#134)
- **Why it matters:** Teams put rules in the system prompt and call it secure; real security needs layered controls enforced outside the model.

## Overview
A security boundary must hold even against a hostile actor, and a prompt is only a probabilistic nudge. Without layered, deterministic controls, one successful injection means total compromise. The prompt is the "staff only" sign; authorization code is the lock.

## Diagram
```text
untrusted text --> [1 Input filters]   soft: reduces noise
                   [2 Prompt hardening] soft: delimiters, roles
                           |
                           v
                      +---------+
                      |  MODEL  |   (assume it can be fooled)
                      +----+----+
                           | proposed action
                           v
                   [3 Authz in code]   HARD: least privilege
                   [4 Validate output] HARD: schemas, rules
                   [5 Human approval]  HARD: high impact
                           |
                           v
                   action + [audit log + alerts]
```
*Soft layers lower the odds; hard layers in code limit the damage.*

## How It Works
- Assume the model can be fooled and ask what happens next.
- Layer 1: filter and classify inputs, strip hidden content. Reduces noise, no guarantee.
- Layer 2: prompt hardening, delimiters and role separation. Soft.
- Layer 3 (hard): minimal-permission tools, authorization checked in code per request.
- Layer 4 (hard): validate outputs and tool arguments against schemas and business rules; human approval for high-impact actions. Layer 5: logging and alerts.

## Example
Output: a non-HR user's request fails in code no matter what the model says. If the model never receives the data, no injection can leak it.

```python
# Wrong: rule only in the prompt
system = "Never reveal salaries."

# Right: code decides what data the model can ever see
def get_salary(user, employee_id):
    if not user.is_hr:
        raise PermissionError("not allowed")
    return db.salary(employee_id)
```

## Watch Out
- Rule of thumb: if breaking it would hurt, enforce it outside the model.
- Prompts and classifiers lower attack rate; code controls cap the damage.
- Test each layer independently so one failure does not hide another.
- Common mistake: counting a guardrail model as a boundary without adversarial testing.

## Remember
Prompts lower the odds of an attack; only code-level controls limit the damage.

## Script Overview
- **Hook:** "Your system prompt says never reveal salaries. Why is that not security?"
  - Show: Face-to-camera, then the prompt text 'Never reveal salaries.' on screen.
- **Point 1:** "A security boundary must hold against a hostile actor; a prompt is only a nudge."
  - Show: Text overlay: 'sign on the door vs lock on the door'.
- **Point 2:** "Assume the model can be fooled, then ask what happens next."
  - Show: The Diagram, highlighting the MODEL box labelled 'can be fooled'.
- **Point 3:** "Soft layers reduce risk; hard layers in code actually limit damage."
  - Show: The Diagram, coloring the soft layers and the hard layers differently.
- **Example:** "Authorization runs in code, so the model never receives data it may not see."
  - Show: The Python code block, comparing the Wrong and Right versions.
- **Takeaway:** "Prompts lower the odds of an attack; only code-level controls limit the damage."
  - Show: Face-to-camera with the Remember line as a text overlay.
