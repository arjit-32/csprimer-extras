# State Machines for AI Workflows

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#117)
- **Why it matters:** A state machine makes the allowed paths explicit, so AI behavior stays within rules you can reason about and test.

## Overview
Multi-step AI flows grow tangled `if` chains, and illegal paths such as sending before approval creep in. A state machine lists the states and the only legal moves between them.

## Diagram
```text
 RECEIVED --> CLASSIFIED --> DRAFTED --+--> APPROVED --> SENT
                                ^      |
                                +---- REJECTED

 DRAFTED --> SENT : illegal, move() raises
```
*Only the arrows drawn are legal.*

## How It Works
- States are stages; transitions are the allowed moves.
- Store the current state explicitly, in a database for long jobs.
- Each state has one handler (an LLM call or code) that returns the next state.
- The model may choose among allowed transitions but cannot invent new ones.

## Example
```python
TRANSITIONS = {"RECEIVED": {"CLASSIFIED"}, "CLASSIFIED": {"DRAFTED"},
    "DRAFTED": {"APPROVED", "REJECTED"}, "REJECTED": {"DRAFTED"},
    "APPROVED": {"SENT"}}
def move(job, new):
    if new not in TRANSITIONS.get(job["state"], set()):
        raise ValueError(f"illegal: {job['state']} -> {new}")
    job["state"] = new
```
`move(job, "SENT")` from `DRAFTED` raises, so nothing ships unapproved.

## Watch Out
- Persist state after each transition so a crashed job can resume.
- Keep states few and meaningful, and validate model-chosen transitions against the allowed set.

## Key Takeaways
- Explicit states make legal paths testable.
- Rules live in code; the model only picks among allowed moves.
- Persisted state gives resumability and an audit trail.

## Remember
The model can choose among allowed moves, but the rules live in code.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [LangChain blog: LangGraph, controlled flows as state machines](https://blog.langchain.com/langgraph) · credit: LangChain
- [LangGraph docs: Graph API (state, nodes, edges)](https://docs.langchain.com/oss/python/langgraph/graph-api/index.html) · credit: LangChain
