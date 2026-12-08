# Why Prompt Instructions Are Not a Security Boundary

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#134)
- **Why it matters:** Teams put rules in the system prompt and call it secure; real security needs layered controls enforced outside the model.

## Overview
A security boundary must hold against a hostile actor, and a prompt is only a probabilistic nudge. The prompt is the "staff only" sign; authorization code is the lock.

## Diagram
```text
untrusted text --> [Input filters]     soft
                   [Prompt hardening]  soft
                        |
                    +---------+
                    |  MODEL  |  (assume it can be fooled)
                    +----+----+
                         | proposed action
                [Authz in code]     HARD
                [Validate output]   HARD
                [Human approval]    HARD (high impact)
                         |
                      action + audit log
```
*Soft layers lower the odds; hard layers in code limit the damage.*

## How It Works
- Assume the model can be fooled, then ask what happens next.
- Soft layers (input filters, delimiters, role separation) reduce noise but guarantee nothing.
- Hard layers run in code: least-privilege tools, per-request authorization, output validation.
- Add human approval for high-impact actions, plus logging and alerts.

## Example
```python
# Wrong: rule only in the prompt
system = "Never reveal salaries."

# Right: code decides what data the model can ever see
def get_salary(user, employee_id):
    if not user.is_hr:
        raise PermissionError("not allowed")
    return db.salary(employee_id)
```
- If the model never receives the data, no injection can leak it.

## Watch Out
- If breaking a rule would hurt, enforce it outside the model.
- A guardrail model is not a boundary until adversarially tested.

## Key Takeaways
- Prompts lower the odds of an attack.
- Code-level controls limit the damage.
- Test each layer independently.

## Remember
Prompts lower the odds of an attack; only code-level controls limit the damage.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Red Hat: defending against prompt injection and unsafe actions (input, output, runtime guardrails)](https://www.redhat.com/en/blog/ai-security-defending-against-prompt-injection-and-unsafe-actions) · credit: Red Hat
- [AWS Prescriptive Guidance: LLM input and guardrail layers diagram](https://docs.aws.amazon.com/prescriptive-guidance/latest/llm-prompt-engineering-best-practices/faq.html) · credit: AWS
