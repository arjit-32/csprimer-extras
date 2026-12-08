# Human-in-the-Loop: When AI Must Ask Permission

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#120)
- **Why it matters:** Some actions are costly or irreversible; a human gate turns an AI mistake from an incident into a rejected suggestion.

## Overview
Models are sometimes confidently wrong. For deleting data, spending money or emailing customers, one wrong call is expensive. A human gate works like a pull request for actions.

## Diagram
```text
 agent requests action
   risky tool? --no--> execute, log
        | yes
 save pending action + workflow state --> human: approve / reject / edit
        approved: execute + log who      rejected: resume as denied
```
*Risky actions pause for a human; the gate lives in code.*

## How It Works
- Classify by risk: read-only runs automatically; irreversible or external-facing needs approval.
- On a gated call, do not execute. Persist the pending action and workflow state.
- Show the human tool, arguments, affected records and reason, then resume with the decision.
- Record who approved what and when. The model cannot approve itself.

## Example
```python
RISKY = {"send_email", "delete_record", "issue_refund"}
if call.name in RISKY:
    pid = db.save_pending(call, user)
    return f"Awaiting human approval (id={pid})."
```
An approval endpoint later loads the call by id and runs it only if a human approves. `db` is a placeholder.

## Watch Out
- Gate only what matters, or people rubber-stamp. Expire stale requests.
- Asking the model "are you sure?" is not oversight.

## Key Takeaways
- Gate irreversible or external actions behind a human.
- Persist the pending action so the workflow can pause and resume.
- Authenticate approvers and log every decision.

## Remember
The agent proposes and a human approves, with the gate enforced in code.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [LangGraph docs: human-in-the-loop (interrupt, approve, resume)](https://docs.langchain.com/oss/python/langgraph/human-in-the-loop) · credit: LangChain
