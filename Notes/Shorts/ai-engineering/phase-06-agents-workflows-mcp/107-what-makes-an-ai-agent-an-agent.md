# What Makes an AI Agent an Agent?

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#107)
- **Why it matters:** Knowing the real ingredients of an agent lets you build one deliberately instead of calling any LLM call an agent.

## Overview
A plain LLM can only produce text; it cannot look up live data or change anything. An agent wraps the LLM with a goal, tools, a loop and state so it can perceive, decide, act and check the result. Without these parts you get a model that talks about doing things but never does them.

## Diagram
```text
 +--------------------------------------------------+
 | goal + instructions (system prompt)              |
 |                                                  |
 |   +-------+   tool call   +-------+              |
 |   | model | ------------> | tools |              |
 |   +---+---+ <------------ +-------+              |
 |       ^       result                             |
 |       |                                          |
 |   state / memory (message history)               |
 +--------------------------------------------------+
 loop until final answer or limit
```
*An agent is a model plus tools, a loop and state, all wrapped by a goal.*

## How It Works
- Goal and instructions: a system prompt describing the job and rules.
- Model: reasons over the conversation and chooses between answering and calling a tool.
- Tools: functions your code exposes, described with name, description and parameter schema.
- Loop: your code runs the chosen tool, appends the result to the context, calls the model again.
- State/memory: message history (optionally external storage) so it knows what it already did.
- Stop condition: a final answer, or your code hits a limit.

## Example
Asked "Which of our vendor contracts expire this quarter?":
- Without agent parts: the model guesses or says it cannot know.
- As an agent: it calls `search_contracts(expiry="this_quarter")`, reads the rows, maybe calls `get_contract(id)`, then summarises.
- The difference is that the model's output triggers real actions, and results feed its next decision.

## Watch Out
- The model only requests actions; your code executes them, so you control what is possible.
- Keep the tool list small and clear; too many tools hurt selection.
- Log every step: model request, tool call, result.
- Common mistake: no stop condition, so the loop runs far longer than intended.

## Remember
Agent equals model plus tools plus loop plus state; without the loop you just have a chatbot with a tool.

## Script Overview
- **Hook:** "A plain LLM can only talk about doing things. What turns it into an agent?"
  - Show: Face to camera, then the Diagram appearing.
- **Point 1:** "Give it a goal, a model, and tools described by name and schema."
  - Show: The Diagram's outer box and the model and tools boxes.
- **Point 2:** "Add a loop that runs the tool and feeds the result back."
  - Show: The arrows between model and tools in the Diagram.
- **Point 3:** "Add state so it knows what it already did, and a stop condition."
  - Show: The state line at the bottom of the Diagram.
- **Example:** "Asked which vendor contracts expire this quarter, it calls search_contracts instead of guessing."
  - Show: Text overlay of the two outcomes from the Example section.
- **Takeaway:** "Agent equals model plus tools plus loop plus state."
  - Show: Face to camera with the line as a text overlay.
