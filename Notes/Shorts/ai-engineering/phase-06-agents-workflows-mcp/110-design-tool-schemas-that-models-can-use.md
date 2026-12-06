# Design Tool Schemas That Models Can Use

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#110)
- **Why it matters:** The schema is the contract between the model and your code; a clear one cuts wrong arguments and retries.

## Overview
The model generates tool arguments as JSON, so it needs to know exactly what each field means and which values are allowed. Ambiguous schemas lead to invented fields, wrong formats and wrong calls. The schema is the contract between model and code.

## How It Works
- Most providers describe a tool as name, description and a JSON Schema for parameters.
- Name: specific verb plus noun (`search_policies`, not `search`).
- Description: what it does, when to use it, what it returns, any limits.
- Parameters: each with a type and short description; use `enum` for fixed choices, `required`, and min/max where supported.
- Prefer a few flat parameters over deeply nested objects.
- Return concise, structured results, since output goes back into the context.

## Example
```python
tool = {
    "name": "search_policies",
    "description": "Search HR policy docs. Use for leave, benefits, conduct.",
    "parameters": {
        "type": "object",
        "properties": {
            "query": {"type": "string", "description": "Keywords, not a full sentence"},
            "department": {"type": "string", "enum": ["hr", "finance", "it"]},
            "limit": {"type": "integer", "minimum": 1, "maximum": 10},
        },
        "required": ["query"],
    },
}
```
The enum stops invented departments and the bounds stop huge result sets. The wrapper key (`parameters` vs `input_schema`) differs per provider.

## Watch Out
- Treat schema changes like API changes: version and test them.
- Still validate arguments in code (#111); the schema alone is not enough.
- Keep outputs small; huge results burn tokens and distract the model.
- Common mistake: free-text parameters where an enum would remove ambiguity.

## Remember
Design the tool like an API for a smart new colleague who cannot ask questions.

## Script Overview
- **Hook:** "Your model invented a department that does not exist. What stopped it from doing that?"
  - Show: Face to camera, then a text overlay of the bad call.
- **Point 1:** "The schema is the contract between the model and your code."
  - Show: The tool dict in the Python code block.
- **Point 2:** "Use specific names, clear descriptions, and an enum for fixed choices."
  - Show: Highlight name, description and the enum line.
- **Point 3:** "Keep parameters flat, and return small structured results."
  - Show: Text overlay: flat params, concise output.
- **Example:** "The enum stops invented departments, and the bounds stop huge result sets."
  - Show: The code block, highlighting enum and maximum.
- **Takeaway:** "Design the tool like an API for a smart new colleague who cannot ask questions."
  - Show: Face to camera with the line as a text overlay.
