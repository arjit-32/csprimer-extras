# How to Build a Safe Tool-Calling Loop

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#59)
- **Why it matters:** Real tasks need several tool calls in a row, and an uncontrolled loop can run forever, cost a fortune or do damage.

## Overview
Real tasks need several tool calls in a row, and without limits a confused model can loop endlessly, repeat a write action or burn the budget. A safe loop is a while-loop with a seatbelt: call the model, run requested tools, feed results back, and stop on a final answer or a limit.

## Diagram
```text
start: messages + tools
   v
+-> call model
|     v
|   tool calls in reply? --no--> return final answer
|     | yes
|     v
|   validate + run each tool (#58)
|     v
|   append results to messages
|     v
+-- steps < max_steps, time and budget left?
      | no
      v
   graceful failure message
```
*The loop ends on a final answer or on any hard limit.*

## How It Works
- Send messages and tools to the model.
- If the reply has no tool calls, return it as the final answer.
- Otherwise validate and run each tool (#58), append the results to the messages, and call the model again.
- Hard limits: maximum iterations, total time, token budget, and a cap on calls per tool.
- Return tool errors to the model as results so it can adapt, but never leak internals.
- Make write tools idempotent or confirm them, since retries can repeat them.

## Example
```python
def run(model, tools, messages, max_steps=5):
    for _ in range(max_steps):
        reply = model(messages)
        if not reply.tool_calls:
            return reply.text
        for call in reply.tool_calls:
            messages.append(execute_safely(call))
    return "Sorry, I could not finish that."
```
`max_steps` guarantees the loop ends, and `execute_safely` is the validated, authorised executor from #58. The last line is a graceful failure rather than an exception shown to the user.

## Watch Out
- Log each step, tool, arguments and duration; loops are hard to debug otherwise.
- Latency grows with each round trip; set a total deadline.
- Detect repeated identical calls and stop; use idempotency keys for actions with side effects.
- Common mistake: no iteration cap.

## Remember
Every tool loop needs a hard cap on steps, time and budget so it always ends.

## Script Overview
- **Hook:** "An agent loop with no limit can run all night and cost a fortune."
  - Show: face-to-camera with a cost counter text overlay climbing.
- **Point 1:** "Call the model, run validated tools, append results, and repeat until a final answer."
  - Show: the Diagram's main loop.
- **Point 2:** "Cap iterations, time, tokens and calls per tool."
  - Show: the Diagram's limit check at the bottom.
- **Point 3:** "Make write tools idempotent and stop on repeated identical calls."
  - Show: text overlay: idempotent writes, detect repeats.
- **Example:** "A five-step loop ends with a graceful apology if it is unfinished."
  - Show: the code block, highlighting max_steps and the last line.
- **Takeaway:** "Every tool loop needs a hard cap so it always ends."
  - Show: face-to-camera with the Remember line overlaid.
