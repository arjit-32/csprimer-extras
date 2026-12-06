# Validate Tool Arguments Before Execution

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#111)
- **Why it matters:** Model-generated arguments are untrusted input; running them unchecked is how bugs and security holes get in.

## Overview
Model-generated arguments are untrusted input, like a request from a browser. Models can produce malformed JSON, wrong types, missing fields, out-of-range values, or values influenced by malicious text in documents (prompt injection). Unchecked, these reach your database, shell or API.

## Diagram
```text
 model output (untrusted)
        |
        v
 +-------+   +----------+   +-----------+   +---------+
 | parse |-->| validate |-->| authorize |-->| execute |
 +-------+   +----------+   +-----------+   +---------+
     |            |              |
     +------------+--------------+
                  v
   fail: skip execution, return short error
   to the model so it can retry (capped)
```
*Arguments pass parse, validate and authorize before anything executes.*

## How It Works
- Pipeline: parse, validate, authorize, execute; never the other way around.
- Parse the arguments JSON and handle parse failure.
- Validate against a schema: types, required fields, ranges, enums, string length.
- Check business rules the schema cannot express (does the record exist, is the date in the future).
- On failure, do not execute; return a short, specific error as the tool result so the model can retry.
- Still use parameterized queries and safe APIs; validation does not replace them.

## Example
```python
from pydantic import BaseModel, Field, ValidationError
class SearchArgs(BaseModel):
    query: str = Field(min_length=2, max_length=200)
    limit: int = Field(default=5, ge=1, le=10)
try:
    args = SearchArgs(**raw_args)
except ValidationError as e:
    return f"Invalid arguments: {e.errors()[0]['msg']}"
```
If the model sends `limit=500`, the tool never runs and the model gets a clear message, then retries.

## Watch Out
- Define one Pydantic model per tool and reuse it to generate the JSON schema.
- Cap retries on validation errors so the loop cannot spin.
- Log failed validations; a high rate points to a bad schema or description.
- Common mistake: assuming the schema was enforced, when a provider may only guide, not guarantee, the output.

## Remember
Treat the model like an external client: validate every call.

## Script Overview
- **Hook:** "The model's tool arguments look fine. Would you run them without checking?"
  - Show: Face to camera, then a text overlay: limit=500.
- **Point 1:** "Model-generated arguments are untrusted input, like a request from a browser."
  - Show: Text overlay: browser request equals model output.
- **Point 2:** "The order is parse, validate, authorize, then execute, never the other way round."
  - Show: The Diagram's pipeline.
- **Point 3:** "On failure, skip execution and return a short, specific error so it can retry."
  - Show: The Diagram's failure line.
- **Example:** "limit=500 fails the Pydantic model, the tool never runs, and the model retries."
  - Show: The Pydantic code block, highlighting le=10.
- **Takeaway:** "Treat the model like an external client: validate every call."
  - Show: Face to camera with the line as a text overlay.
