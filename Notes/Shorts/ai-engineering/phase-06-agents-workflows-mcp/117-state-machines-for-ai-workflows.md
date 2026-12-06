# State Machines for AI Workflows

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#117)
- **Why it matters:** A state machine makes the allowed paths explicit, so AI behavior stays within rules you can reason about and test.

## Overview
Multi-step AI flows grow tangled `if` chains: which step may run after which, and what if one fails midway? Without explicit states, illegal paths such as sending before approval are possible and hard to spot. A state machine makes the allowed paths explicit.

## Diagram
```text
 RECEIVED --> CLASSIFIED --> DRAFTED --+--> APPROVED --> SENT
                                ^      |
                                |      v
                                +---- REJECTED

 DRAFTED --> SENT   : illegal, move() raises
```
*Only the arrows drawn are legal; everything else is rejected by code.*

## How It Works
- States are the stages the job can be in; transitions are the allowed moves, triggered by events or step results.
- The current state is stored explicitly (in a DB for long jobs).
- Each state has one handler: run an LLM call or code, then return the next state.
- Illegal transitions are rejected by the machine, not by prompts.
- LLM output can choose among allowed transitions (approve or revise) but cannot invent new ones.
- Graph-based orchestration libraries exist, but a dict and a loop is enough to learn.

## Example
```python
TRANSITIONS = {
    "RECEIVED": {"CLASSIFIED"},
    "CLASSIFIED": {"DRAFTED"},
    "DRAFTED": {"APPROVED", "REJECTED"},
    "REJECTED": {"DRAFTED"},
    "APPROVED": {"SENT"},
}
def move(job, new_state):
    if new_state not in TRANSITIONS.get(job["state"], set()):
        raise ValueError(f"illegal: {job['state']} -> {new_state}")
    job["state"] = new_state
```
Calling `move(job, "SENT")` from `DRAFTED` raises, so nothing is sent without approval.

## Watch Out
- Persist state after each transition so work can resume (#118).
- Logged transitions with timestamps give an audit trail; put retry limits per state.
- Keep states few and meaningful, not one per tiny detail.
- Common mistake: letting model text decide the next state without checking it against the allowed set.

## Remember
The model can choose among allowed moves, but the rules live in code.

## Script Overview
- **Hook:** "Can your AI workflow send an email before anyone approved it?"
  - Show: Face to camera, then the Diagram appearing.
- **Point 1:** "States are the stages of a job, and transitions are the allowed moves."
  - Show: The Diagram's boxes and arrows.
- **Point 2:** "The current state is stored explicitly, and illegal moves are rejected by code."
  - Show: The TRANSITIONS dict in the code block.
- **Point 3:** "The model can choose among allowed moves, but it cannot invent new ones."
  - Show: Highlight the DRAFTED to APPROVED or REJECTED branch.
- **Example:** "Calling move to SENT from DRAFTED raises an error, so nothing is sent without approval."
  - Show: The code block, then the Diagram's illegal line.
- **Takeaway:** "The model can choose among allowed moves, but the rules live in code."
  - Show: Face to camera with the line as a text overlay.
