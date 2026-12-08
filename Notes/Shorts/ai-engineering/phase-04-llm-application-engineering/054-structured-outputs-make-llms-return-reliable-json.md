# Structured Outputs: Make LLMs Return Reliable JSON

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#54)
- **Why it matters:** Your code needs predictable data, not prose it has to parse with regex.

## Overview
Free text is fragile to parse: one extra sentence breaks your code. Structured outputs give the model a form (a schema) to fill in, so your code gets predictable data.

## How It Works
- Describe the shape (field names, types, allowed values) as a JSON Schema or Pydantic model.
- Many providers can constrain generation to a schema. Plain "JSON mode" only guarantees valid JSON, not your fields. Check what your provider offers.
- Without that, ask for JSON in the prompt and parse it yourself.
- Always validate on your side anyway.

## Example
```python
class Ticket(BaseModel):
    team: Literal["HR", "IT", "Finance"]
    urgent: bool

t = Ticket.model_validate_json('{"team": "IT", "urgent": true}')
```
- `Literal` limits `team` to three values, and a wrong shape raises. The same schema can be sent to the model as its target.

## Watch Out
- Keep schemas small and flat, with clear field names. Huge nested schemas hurt reliability.
- Valid JSON does not mean correct content.

## Key Takeaways
- Give the model a schema, not a blank page.
- Prefer provider-native structured output when available.
- Still validate, and plan for failure.

## Remember
Give the model a schema to fill in, then still validate what comes back.
