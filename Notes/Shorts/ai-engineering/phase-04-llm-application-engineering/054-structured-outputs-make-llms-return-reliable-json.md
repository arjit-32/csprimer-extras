# Structured Outputs: Make LLMs Return Reliable JSON

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#54)
- **Why it matters:** Your code needs predictable data, not prose it has to parse with regex.

## Overview
Free text is hard to parse: a missing comma or extra sentence breaks downstream code. Structured outputs hand the model a form (the schema) to fill in instead of a blank page, so your code gets predictable data.

## How It Works
- Describe the shape you want (field names, types, allowed values) as a JSON Schema or a Pydantic model.
- Many providers offer a structured output or JSON mode that constrains generation to a schema; support and details vary, so check your provider.
- Without that feature, instruct the model to answer in JSON and parse it yourself.
- Even with constraints, always parse and validate on your side (#55, #56).
- Keep schemas small, give fields clear names and descriptions, and use enums for fixed choices.

## Example
```python
from pydantic import BaseModel
from typing import Literal

class Ticket(BaseModel):
    team: Literal["HR", "IT", "Finance"]
    urgent: bool

raw = '{"team": "IT", "urgent": true}'   # model output
t = Ticket.model_validate_json(raw)
print(t.team, t.urgent)  # IT True
```
`Literal` limits `team` to three values and `model_validate_json` raises if the shape is wrong. The same schema can be sent to the model as the target format.

## Watch Out
- Use provider-native structured output when available; it greatly reduces invalid JSON.
- Deeply nested or huge schemas reduce reliability and increase tokens.
- Always handle the failure case (#56).
- Common mistake: assuming valid JSON means correct content (#55).

## Remember
Give the model a schema to fill in, then still validate what comes back.

## Script Overview
- **Hook:** "Stop parsing LLM prose with regex."
  - Show: face-to-camera with a crossed-out regex as text overlay.
- **Point 1:** "Define a schema with field names, types and allowed values."
  - Show: the code block's Ticket class.
- **Point 2:** "Use provider structured output where available; support varies."
  - Show: text overlay: check your provider's docs.
- **Point 3:** "Always validate on your side, and handle failure."
  - Show: the code block's model_validate_json line.
- **Example:** "A Pydantic Ticket model accepts only HR, IT or Finance."
  - Show: the code block and its printed output.
- **Takeaway:** "Schema in, validated data out."
  - Show: face-to-camera with the Remember line overlaid.
