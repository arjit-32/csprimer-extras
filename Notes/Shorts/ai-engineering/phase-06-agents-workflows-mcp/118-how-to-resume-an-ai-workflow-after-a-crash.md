# How to Resume an AI Workflow After a Crash

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#118)
- **Why it matters:** LLM workflows are slow, costly and call external systems; restarting from scratch wastes money and can repeat side effects.

## Overview
A 10-step workflow that dies at step 8 should not redo the paid LLM calls of steps 1 to 7, or send the email twice. Think of a video game save point.

## Diagram
```text
 step1 -> step2 -> step3 -> step4 -> step5
  save     save     save    X crash
 rerun(same run_id): skip 1-3, re-run 4, continue 5
```
*Checkpoints after each step let a rerun skip finished work.*

## How It Works
- Give every run an ID and checkpoint after each step: state plus that step's output.
- On restart, load unfinished runs and continue from the last completed step.
- Make steps idempotent; use idempotency keys for emails and payments.
- The risky gap is a crash after the side effect but before the save, so the key or an external check must cover it.

## Example
```python
rec = db.load(run_id) or {"done": {}}
for name, fn in STEPS:
    if name in rec["done"]: continue       # finished before crash
    rec["done"][name] = fn(rec["done"])
    db.save(run_id, rec)                   # checkpoint
```
`db` is a placeholder. Rerunning after a crash at step 3 reuses saved outputs of steps 1 and 2.

## Watch Out
- Save LLM outputs; replaying a model call may give a different answer.
- Checkpointing only at the end defeats the purpose.

## Key Takeaways
- Checkpoint after every step.
- Make side effects idempotent.
- Reuse saved outputs instead of re-calling the model.

## Remember
Checkpoint after every step and make every step idempotent.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [LangChain docs: durable execution (checkpoints and resume)](https://docs.langchain.com/oss/python/durable-execution) · credit: LangChain
- [Arize glossary: what is durable execution (replay and resume point)](https://arize.com/glossary/durable-execution/) · credit: Arize
