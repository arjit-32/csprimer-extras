# Where Human Approval Fits in an Agent Workflow

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#196)
- **Why it matters:** Agents that act on real systems need checkpoints where a human can approve risky steps.

## Overview
Agents can send emails, change records or spend money, and models make mistakes or follow injected instructions. Approval limits damage for high-impact actions without slowing safe ones, like a manager signing off only on big requests.

## Diagram
```text
 agent proposes action --> risk class?
   read-only        --> run automatically
   reversible write --> run + log
   high impact      --> PAUSE, save state
                          human sees action, target, params
                          approve / edit / reject
                          execute exact args, resume
```
*Safe steps run alone. Risky ones wait for a human.*

## How It Works
- Classify tools by risk: read-only, reversible writes, high-impact or irreversible.
- On a risky call, pause the workflow and save its state.
- Show exactly what will happen: action, target, parameters, reason.
- On approval, execute and resume. On rejection, tell the agent or end the run. Record who approved.

## Example
```python
RISKY = {"send_email", "issue_refund", "delete_record"}

def run_tool(name, args, user):
    if name in RISKY:
        return save_pending(name, args, user)   # wait for approval
    return TOOLS[name](**args)
```
- Approval is tied to the exact arguments shown, so they cannot be swapped afterwards.

## Watch Out
- Approval can take hours, so it needs durable state, expiry and escalation.
- Too many prompts cause rubber-stamping. Gate only what matters.

## Key Takeaways
- Auto-run safe steps, gate risky ones.
- Approve the exact action, not a summary.
- Store state so approvals can wait.

## Remember
Let agents do the safe steps, and make a human approve the exact risky one.
