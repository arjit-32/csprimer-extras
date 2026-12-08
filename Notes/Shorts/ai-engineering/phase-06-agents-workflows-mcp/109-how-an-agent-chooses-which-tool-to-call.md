# How an Agent Chooses Which Tool to Call

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#109)
- **Why it matters:** Most "the agent did something dumb" bugs are tool-selection bugs, and they are fixed in the tool descriptions, not the model.

## Overview
The model must map a fuzzy request onto one of your precise functions, but it never sees your code. It sees only each tool's name, description and parameter schema. Most "the agent did something dumb" bugs are tool-selection bugs fixed in the descriptions, not the model.

## How It Works
- Tool definitions (name, description, parameters) are sent with each request.
- The model is trained to emit a structured tool call (name plus JSON arguments) when it judges a tool useful, or plain text otherwise.
- Selection is a learned prediction from the conversation and tool text, not a rule engine, so it can be wrong.
- Many providers let you let the model choose, force a specific tool, or forbid tools; option names vary.
- More tools and overlapping descriptions increase confusion; fewer, distinct tools work better.

## Example
- Bad: `search` ("Search stuff") and `lookup` ("Find information"): vague and overlapping.
- Better: `search_hr_policies` ("Full-text search over HR policy documents. Use for leave, benefits, conduct questions.") and `get_employee_directory_entry` ("Look up one employee's team and manager by exact name.").
- Now "who is Priya's manager?" clearly maps to the second tool.

## Watch Out
- Write descriptions for the model: say when to use the tool and when not to.
- Keep the active tool set small; filter tools per task if you have dozens.
- Measure chosen versus expected tool in your evals.
- Use forced tool choice for steps that must always call a specific tool.
- Common mistake: blaming the model before reading your own tool descriptions.

## Remember
Tool selection is a prediction from text, so the description is the interface.

## Script Overview
- **Hook:** "Your agent picked the wrong tool. Is the model dumb, or is your description?"
  - Show: Face to camera, then a text overlay: search vs lookup.
- **Point 1:** "The model never sees your code, only each tool's name, description and schema."
  - Show: Text overlay showing a tool definition.
- **Point 2:** "Selection is a prediction from text, not a rule engine, so it can be wrong."
  - Show: Text overlay: prediction, not rules.
- **Point 3:** "Fewer, distinct tools with clear 'use when' descriptions work better."
  - Show: Side-by-side bad and better names from the Example section.
- **Example:** "With distinct descriptions, who is Priya's manager clearly maps to the directory tool."
  - Show: The bad and better tool lists on screen.
- **Takeaway:** "Tool selection is a prediction from text, so the description is the interface."
  - Show: Face to camera with the line as a text overlay.
