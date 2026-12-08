# Design Tool Schemas That Models Can Use

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#110)
- **Why it matters:** The schema is the contract between the model and your code; a clear one cuts wrong arguments and retries.

## Overview
The model writes tool arguments as JSON, so it must know what each field means and which values are allowed. Treat the schema like an API for a smart new colleague who cannot ask questions.

## How It Works
- A tool is a name, a description and a JSON Schema for parameters.
- Name: verb plus noun (`search_policies`, not `search`).
- Description: what it does, when to use it, what it returns.
- Parameters: types, short descriptions, `enum` for fixed choices, `required`, min/max. Prefer a few flat fields.

## Example
```python
"parameters": {"type": "object", "properties": {
    "query": {"type": "string", "description": "Keywords, not a sentence"},
    "department": {"type": "string", "enum": ["hr", "finance", "it"]},
    "limit": {"type": "integer", "minimum": 1, "maximum": 10}},
  "required": ["query"]}
```
The enum stops invented departments; the bounds stop huge result sets. The wrapper key (`parameters` vs `input_schema`) differs per provider.

## Watch Out
- Keep outputs small and structured; they go back into the context.
- Still validate arguments in code. Version schema changes like API changes.

## Key Takeaways
- A precise schema prevents invented fields and wrong formats.
- Use enums and bounds instead of free text.
- The schema guides the model; your code must still check.

## Remember
Design the tool like an API for a smart new colleague who cannot ask questions.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Anthropic Engineering: Writing effective tools for agents](https://anthropic.com/engineering/writing-tools-for-agents) · credit: Anthropic
