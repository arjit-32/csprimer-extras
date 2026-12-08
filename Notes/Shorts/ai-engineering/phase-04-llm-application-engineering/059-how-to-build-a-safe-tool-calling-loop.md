# How to Build a Safe Tool-Calling Loop

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#59)
- **Why it matters:** Real tasks need several tool calls in a row, and an uncontrolled loop can run forever, cost a fortune or do damage.

## Overview
Real tasks need several tool calls in a row. Without limits, a confused model can loop forever, repeat a write, or burn your budget. A safe loop is a while-loop with a seatbelt.

## Diagram
```text
call model -> tool calls? --no--> return final answer
                 | yes
          validate + run each tool
                 |
          append results to messages
                 |
          steps/time/budget left? --no--> graceful failure
                 | yes -> call model again
```
*The loop ends on a final answer or a hard limit.*

## How It Works
- No tool calls in the reply means it is the final answer.
- Otherwise validate and run each tool, append results, call again.
- Hard limits: max steps, total time, token budget.
- Return tool errors to the model as results so it can adapt. Do not leak internals.

## Example
```python
for _ in range(max_steps):          # guaranteed to end
    reply = model(messages)
    if not reply.tool_calls: return reply.text
    for call in reply.tool_calls:
        messages.append(execute_safely(call))
return "Sorry, I could not finish that."
```

## Watch Out
- Stop on repeated identical calls; make write tools idempotent.
- Log every step with tool, arguments and duration.

## Key Takeaways
- Every loop needs a step cap and a deadline.
- End with a graceful message, not an exception.
- Run each tool through the same validated executor.

## Remember
A tool loop without a cap is an outage waiting to happen.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Strands Agents docs: the agent loop (model, tool, model again)](https://strandsagents.com/docs/user-guide/concepts/agents/agent-loop/) · credit: Strands Agents
