# Human-in-the-Loop: When AI Must Ask Permission

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#120)
- **Why it matters:** Some actions are costly or irreversible; a human gate turns an AI mistake from an incident into a rejected suggestion.

## Overview
Models are sometimes confidently wrong. For deleting data, spending money, emailing customers or changing production, one wrong call is expensive. A human gate turns an AI mistake from an incident into a rejected suggestion, like a pull request for actions.

## Diagram
```text
 agent requests action
         |
         v
   risky tool? ---- no ----> execute, log
         |
        yes
         v
 +----------------------+     +-----------------+
 | save pending action  | --> | human reviews   |
 | + workflow state     |     | approve/reject/ |
 +----------------------+     | edit            |
                              +--------+--------+
                       approved        |       rejected
                          v            |          v
                   execute + log who        resume: denied
```
*Risky actions pause for a human, and the gate lives in code.*

## How It Works
- Classify actions by risk: read-only (auto), reversible writes (maybe auto with logging), irreversible or external-facing (require approval).
- When the agent requests a gated action, do not execute; persist the pending action and workflow state.
- Show the human exactly what will happen: tool, arguments, affected records, reason.
- The human can approve, reject or edit; resume the workflow with that decision (needs durable state, see #118).
- Record who approved what and when; the approval check lives in code, so the model cannot approve itself.

## Example
```python
RISKY = {"send_email", "delete_record", "issue_refund"}
def execute(call, user):
    if call.name in RISKY:
        pid = db.save_pending(call, user)      # pause here
        return f"Awaiting human approval (id={pid})."
    return TOOLS[call.name](**call.args)
```
A later approval endpoint loads the pending call by id and runs it only if a human approves. `db` is a placeholder.

## Watch Out
- Approval queues need timeouts and clear owners; stale requests should expire, not hang.
- Avoid approval fatigue: gate only what matters, or people rubber-stamp.
- Show a clear preview, not raw JSON.
- Approval is a security control: authenticate approvers and log decisions.
- Common mistake: asking the model "are you sure?" and calling it human oversight.

## Remember
The agent proposes and a human approves, with the gate enforced in code.

## Script Overview
- **Hook:** "Your agent just emailed a customer by mistake. What gate should have stopped it?"
  - Show: Face to camera, then a text overlay: send_email.
- **Point 1:** "Classify actions by risk: read-only runs freely, irreversible ones need approval."
  - Show: Text overlay of the three risk tiers.
- **Point 2:** "For gated actions, save the pending call and pause the workflow."
  - Show: The Diagram's top half.
- **Point 3:** "A human sees exactly what will happen, and approves, rejects or edits."
  - Show: The Diagram's review box.
- **Example:** "Risky tool names return an approval ID, and a later endpoint runs only approved calls."
  - Show: The Python code block, highlighting the RISKY set.
- **Takeaway:** "The agent proposes and a human approves, with the gate enforced in code."
  - Show: Face to camera with the line as a text overlay.
