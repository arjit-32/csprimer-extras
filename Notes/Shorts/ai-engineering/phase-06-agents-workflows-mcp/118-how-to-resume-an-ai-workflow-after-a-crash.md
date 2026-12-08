# How to Resume an AI Workflow After a Crash

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#118)
- **Why it matters:** LLM workflows are slow, costly and call external systems; restarting from scratch wastes money and can repeat side effects.

## Overview
Processes crash, deploys restart servers, APIs time out and rate limits hit. A 10-step workflow that dies at step 8 should not redo steps 1-7 (paid LLM calls) or, worse, send the email twice. Think of a video game save point.

## Diagram
```text
 step1 -> step2 -> step3 -> step4 -> step5
   |        |        |        X crash
  save     save     save

 restart: run(same run_id)
 step1 skip   step2 skip   step3 skip   step4 re-run   step5 ...
 (saved outputs reused; idempotency keys stop duplicate emails)
```
*Checkpoints after each step let a rerun skip finished work.*

## How It Works
- Give every run a unique run ID.
- After each step, checkpoint: persist the current state and the step's output in a database.
- On startup (or queue retry), load incomplete runs and continue from the last completed step.
- Make steps idempotent: running one twice has the same effect as once; use idempotency keys for external calls (payments, emails).
- Mark a step "started" before a side effect and "done" after; handle the ambiguous in-between with idempotency or a check against the external system.
- Durable-execution engines and queue systems automate much of this.

## Example
```python
def run(run_id):
    rec = db.load(run_id) or {"done": {}}
    for name, fn in STEPS:
        if name in rec["done"]:
            continue                       # already finished before crash
        rec["done"][name] = fn(rec["done"])
        db.save(run_id, rec)               # checkpoint
    return rec["done"]
```
After a crash at step 3, rerunning `run(same_id)` skips steps 1-2 and reuses saved outputs. `db` is a placeholder.

## Watch Out
- Save LLM outputs; replaying a model call may give a different answer.
- Use idempotency keys on every side-effecting call.
- Store enough context (inputs, prompt versions) to explain a run later.
- Add timeouts and a dead-letter path for runs that keep failing.
- Common mistake: checkpointing only at the end.

## Remember
Checkpoint after every step and make every step idempotent.

## Script Overview
- **Hook:** "Step 8 of 10 crashes. Do you redo the paid calls or send the email twice?"
  - Show: Face to camera, then a text overlay: step 8 of 10.
- **Point 1:** "Give every run an ID, and checkpoint state and output after each step."
  - Show: The Diagram's save marks.
- **Point 2:** "On restart, load the incomplete run and continue from the last completed step."
  - Show: The Diagram's restart line.
- **Point 3:** "Make steps idempotent, using idempotency keys for emails and payments."
  - Show: Text overlay: same effect once or twice.
- **Example:** "After a crash, rerunning the same run ID skips finished steps and reuses saved outputs."
  - Show: The Python code block, highlighting the continue line.
- **Takeaway:** "Checkpoint after every step and make every step idempotent."
  - Show: Face to camera with the line as a text overlay.
