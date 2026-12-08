# Where Human Approval Fits in an Agent Workflow

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#196)
- **Why it matters:** Agents that act on real systems need checkpoints where a human can approve risky steps.

## Overview
Agents can send emails, change records or spend money, and models make mistakes and can be manipulated by injected instructions. Human approval limits damage for irreversible or high-impact actions without removing automation for safe ones, like a manager's sign-off on big requests.

## Diagram
```text
 Agent proposes action
        |
        v
   risk class? --read-only------> run automatically
        |  --reversible write --> run + log
        |  --high impact -------> PAUSE, save state
                                      |
                                      v
                        Human sees action, target, params
                          approve / edit / reject
                                      |
                           execute exact args, resume
```
*Safe steps run automatically; risky ones wait for a human.*

## How It Works
- Classify tools by risk: read-only (auto), reversible low-impact writes (auto, logged), high-impact or irreversible (approval required).
- When the agent proposes a risky action, pause the workflow and save its state.
- Show the human exactly what will happen (action, target, parameters, reason) with approve, edit and reject options.
- On approval, execute and resume; on rejection, feed the decision back to the agent or end the run.
- Record who approved what and when, with timeouts for pending approvals.

## Example
```python
RISKY = {"send_email", "issue_refund", "delete_record"}

def run_tool(name, args, user):
    if name in RISKY:
        return save_pending(name, args, user)   # wait for approval
    return TOOLS[name](**args)
```
Risky calls do not execute; they become a pending approval item and the run is paused or saved. Approval must be tied to the exact arguments shown, so they cannot be swapped afterwards.

## Watch Out
- Approval needs durable state (database, workflow engine), since it can take hours.
- Too many approvals cause fatigue and rubber-stamping; gate only what matters.
- Show clear, concise summaries, not raw model reasoning.
- Do not show a summary while the actual call uses different parameters; define who can approve, plus escalation and expiry.

## Remember
Let agents handle the safe steps automatically, and make a human approve the exact risky action.

## Script Overview
- **Hook:** "Your agent just refunded the wrong customer."
  - Show: face-to-camera with a text overlay: refund sent
- **Point 1:** "Classify actions by risk: read-only, reversible, irreversible."
  - Show: the diagram, highlighting the three risk branches
- **Point 2:** "Pause risky actions, save state, and show the human exactly what will run."
  - Show: the diagram, highlighting the pause and human step
- **Point 3:** "Log approvals, expire pending ones, and avoid approval fatigue."
  - Show: text overlay: audit log, expiry, fewer approvals
- **Example:** "Send email and refund calls become pending items instead of executing."
  - Show: the RISKY set code block
- **Takeaway:** "Automate the safe; approve the risky."
  - Show: face-to-camera with the Remember line as text overlay
