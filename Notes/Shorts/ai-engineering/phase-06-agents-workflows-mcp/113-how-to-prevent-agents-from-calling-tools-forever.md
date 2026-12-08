# How to Prevent Agents from Calling Tools Forever

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#113)
- **Why it matters:** An unbounded loop is a cost and reliability bug; one stuck agent can burn a large bill or hang a request.

## Overview
Models can repeat the same failing call, flip between two tools, or search without converging. Every iteration costs tokens and time, so the loop needs independent limits that always end it.

## How It Works
- Max steps: a hard cap on iterations.
- Budgets: token or cost limit and a wall-clock timeout, per tool call and per run.
- Repeat detection: same tool plus same arguments again means tell the model to try something else.
- Graceful exit: one last tool-free call for the best answer so far, or a clear failure. Log the stop reason.

## Example
```python
seen = set()
for step in range(MAX_STEPS):
    ...
    key = (call.name, str(call.args))
    if key in seen: result = "Already tried. Try something different or answer."
    else: seen.add(key); result = run_tool(call)
```
A repeated failing search is caught on its second occurrence, not at the cap.

## Watch Out
- Steps alone do not bound cost or time; use several limits together.
- Alert on runs that hit a limit, and avoid retries inside tools that multiply with the agent's own.

## Key Takeaways
- Every agent needs a hard cap on steps, spend and time.
- Detect repeats instead of waiting for the cap.
- Always log why the agent stopped.

## Remember
Bound steps, money and time, and always log why the agent stopped.
