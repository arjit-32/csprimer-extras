# How to Prevent Agents from Calling Tools Forever

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#113)
- **Why it matters:** An unbounded loop is a cost and reliability bug; one stuck agent can burn a large bill or hang a request.

## Overview
Models can repeat the same failing call, oscillate between two tools, or keep searching without converging. Each iteration costs tokens and time and grows the context, so an unbounded loop is a cost and reliability bug. You need independent limits so the loop always ends.

## How It Works
- Max steps: a hard cap on loop iterations.
- Token or cost budget: stop when spend for the request exceeds a limit.
- Wall-clock timeout: per tool call and for the whole run.
- Repeat detection: same tool plus same arguments again means stop or tell the model to try something different.
- Per-tool call limits, for example at most 3 searches.
- Graceful exit: make one last tool-free call asking for the best answer so far, or return a clear failure; log the stop reason.

## Example
```python
seen = set()
for step in range(MAX_STEPS):            # hard cap
    reply = call_llm(messages, tools)
    ...
    for call in reply.tool_calls:
        key = (call.name, str(call.args))
        if key in seen:                  # exact repeat -> likely stuck
            result = "You already tried this. Try a different approach or answer."
        else:
            seen.add(key)
            result = run_tool(call)
```
A repeated failing search is caught on its second occurrence instead of looping to the cap.

## Watch Out
- Use several limits together; steps alone do not bound cost or time.
- Choose limits from real traces, a bit above what successful runs need.
- Alert on runs that hit a limit; they reveal prompt or tool problems.
- Common mistake: retry-on-error inside tools that multiplies with the agent's own retries.

## Remember
Bound steps, money and time, and always log why the agent stopped.

## Script Overview
- **Hook:** "One stuck agent can burn a huge bill while repeating the same failing call."
  - Show: Face to camera, then a text overlay of a growing cost counter.
- **Point 1:** "Models repeat calls, oscillate between tools, or never converge."
  - Show: Text overlay listing the three failure patterns.
- **Point 2:** "Use independent limits: steps, token budget, timeout, and per-tool caps."
  - Show: Text overlay list of the four limits.
- **Point 3:** "Detect exact repeats, and make one last tool-free call for the best answer."
  - Show: The seen set in the code block.
- **Example:** "A repeated failing search is caught on its second occurrence instead of looping to the cap."
  - Show: The Python code block, highlighting key in seen.
- **Takeaway:** "Bound steps, money and time, and always log why the agent stopped."
  - Show: Face to camera with the line as a text overlay.
