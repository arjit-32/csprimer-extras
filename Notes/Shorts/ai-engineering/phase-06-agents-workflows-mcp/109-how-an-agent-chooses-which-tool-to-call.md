# How an Agent Chooses Which Tool to Call

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#109)
- **Why it matters:** Most "the agent did something dumb" bugs are tool-selection bugs, and they are fixed in the tool descriptions, not the model.

## Overview
The model never sees your code. It sees only each tool's name, description and parameter schema, and it must map a fuzzy request onto one of them. The description is the interface.

## How It Works
- Tool definitions (name, description, parameters) are sent with every request.
- The model emits a structured call (name plus JSON arguments) or plain text. This is a learned prediction, not a rule engine, so it can be wrong.
- Providers let you auto-choose, force a specific tool, or forbid tools; option names vary.
- More tools and overlapping descriptions mean more confusion.

## Example
- Bad: `search` ("Search stuff") and `lookup` ("Find information").
- Better: `search_hr_policies` ("Full-text search over HR policies. Use for leave, benefits, conduct.") and `get_employee_entry` ("Team and manager for one employee, by exact name.").
- Now "who is Priya's manager?" clearly maps to the second.

## Watch Out
- Say when to use the tool and when not to. Keep the active tool set small.
- Measure chosen versus expected tool in your evals; read your own descriptions before blaming the model.

## Key Takeaways
- The model chooses tools from text alone.
- Vague or overlapping descriptions cause wrong calls.
- Fewer, distinct, well-described tools win.

## Remember
Tool selection is a prediction from text, so the description is the interface.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Scrimba: how tool use works (request, tool call, result loop)](https://docs.scrimba.com/how-ai-works/tool-use) · credit: Scrimba
- [Vercel: what is an LLM tool (step-by-step flow)](https://vercel.com/kb/guide/what-is-an-llm-tool) · credit: Vercel
