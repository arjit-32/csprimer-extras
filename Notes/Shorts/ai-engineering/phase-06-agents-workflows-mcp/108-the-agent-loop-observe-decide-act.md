# The Agent Loop: Observe, Decide, Act

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#108)
- **Why it matters:** Every agent framework is this loop underneath; if you can write it by hand you can debug any of them.

## Overview
One model call cannot finish multi-step tasks, because the next step depends on what the previous one returned. The agent loop lets the model see results and adapt. Every agent framework is this loop underneath.

## Diagram
```text
 messages = [system, user goal]
        |
        v
 +----------------+   plain text    +--------------+
 | call model     | --------------> | final answer |
 | (with tools)   |                 +--------------+
 +-------+--------+
         | tool calls
         v
 +----------------+
 | run each tool  |
 +-------+--------+
         v
 append results to messages --> back to call model
 (stop at MAX_STEPS)
```
*Decide, act, observe, repeat, with a step cap as the safety net.*

## How It Works
- Start with messages: system prompt plus user goal.
- Call the model with the messages and tool definitions.
- Plain text in the response means the final answer: stop.
- Tool calls mean you run each tool in your code.
- Append the assistant message and tool results, then call the model again.
- Set a maximum step count as a safety net.

## Example
```python
messages = [{"role": "user", "content": goal}]
for step in range(MAX_STEPS):
    reply = call_llm(messages, tools)       # decide
    messages.append(reply)
    if not reply.tool_calls:                # no tool wanted -> done
        return reply.text
    for call in reply.tool_calls:           # act
        result = run_tool(call.name, call.args)
        messages.append({"role": "tool", "id": call.id, "content": result})
raise RuntimeError("step limit reached")
```
Provider-neutral sketch; `call_llm` and `run_tool` are placeholders and message fields differ per provider. The messages list is the agent's memory.

## Watch Out
- Always cap steps (see #113) and set a timeout per tool call.
- Return tool errors to the model as text so it can recover instead of crashing.
- The message list grows each step; watch token cost and context limits.
- Common mistake: ignoring that one model turn can request several tool calls.

## Remember
The loop is simple; the guardrails are the engineering.

## Script Overview
- **Hook:** "Every agent framework hides the same few lines of code. What are they?"
  - Show: Face to camera, then the Python code block.
- **Point 1:** "Call the model with messages and tools. Plain text means you are done."
  - Show: The Diagram's top row.
- **Point 2:** "Tool calls mean you run them and append the results."
  - Show: The Diagram's lower boxes.
- **Point 3:** "Then call the model again, with a maximum step count as a safety net."
  - Show: Highlight the for loop and the RuntimeError in the code.
- **Example:** "The messages list grows each step and serves as the agent's memory."
  - Show: The code block, highlighting messages.append.
- **Takeaway:** "The loop is simple; the guardrails are the engineering."
  - Show: Face to camera with the line as a text overlay.
