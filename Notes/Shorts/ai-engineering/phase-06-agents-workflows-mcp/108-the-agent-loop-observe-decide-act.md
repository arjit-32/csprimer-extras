# The Agent Loop: Observe, Decide, Act

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#108)
- **Why it matters:** Every agent framework is this loop underneath; if you can write it by hand you can debug any of them.

## Overview
An agent is a model plus tools plus this loop. One model call cannot finish multi-step tasks because the next step depends on what the last one returned, so you call the model repeatedly and feed it the results.

## Diagram
```text
 messages = [system, user goal]
        |
        v
 call model (with tools) --plain text--> final answer
        | tool calls
        v
 run each tool -> append results -> call model again
 (stop at MAX_STEPS)
```
*Decide, act, observe, repeat, with a step cap as the safety net.*

## How It Works
- Start with messages: system prompt plus the user goal.
- Call the model with the messages and tool definitions.
- Plain text means the final answer; tool calls mean your code runs them.
- Append the assistant message and tool results, call again. The message list is the agent's memory.

## Example
```python
for step in range(MAX_STEPS):
    reply = call_llm(messages, tools)          # decide
    messages.append(reply)
    if not reply.tool_calls: return reply.text # done
    for call in reply.tool_calls:              # act
        messages.append(tool_result(call, run_tool(call)))
raise RuntimeError("step limit reached")
```
Provider-neutral sketch; message fields differ per provider.

## Watch Out
- Always cap steps, and return tool errors to the model as text so it can recover.
- One model turn can request several tool calls, and the message list grows every step.

## Key Takeaways
- An agent is a loop: call the model, run its tools, feed results back.
- The model requests actions; your code executes them.
- The loop is simple; the guardrails are the engineering.

## Remember
The loop is simple; the guardrails are the engineering.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [ByteByteGo: The agent loop, from answering questions to doing things](https://blog.bytebytego.com/p/the-agent-loop-how-ai-goes-from-answering) · credit: ByteByteGo
- [Hugging Face Agents Course: thought, action, observation cycle](https://huggingface.co/learn/agents-course/en/unit1/agent-steps-and-structure) · credit: Hugging Face
