# Validate Tool Arguments Before Execution

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#111)
- **Why it matters:** Model-generated arguments are untrusted input; running them unchecked is how bugs and security holes get in.

## Overview
Treat tool arguments like a request from a browser. They can be malformed, out of range, or shaped by prompt injection in a document. Validate before anything reaches your database, shell or API.

## Diagram
```text
 model output (untrusted)
   -> parse -> validate -> authorize -> execute
        |         |           |
        +---------+-----------+--> fail: skip, return short error
                                   to the model (retries capped)
```
*Nothing executes until parse, validate and authorize pass.*

## How It Works
- Parse the JSON and handle parse failure.
- Validate types, required fields, ranges, enums and lengths; then business rules (does the record exist).
- On failure do not execute; return a short, specific error as the tool result so the model can retry.
- Keep parameterized queries and safe APIs; validation does not replace them.

## Example
```python
class SearchArgs(BaseModel):
    query: str = Field(min_length=2, max_length=200)
    limit: int = Field(default=5, ge=1, le=10)
try: args = SearchArgs(**raw_args)
except ValidationError as e:
    return f"Invalid arguments: {e.errors()[0]['msg']}"
```
With `limit=500` the tool never runs and the model gets a clear message.

## Watch Out
- A provider may guide but not guarantee schema-valid output, so never assume it.
- Cap validation retries and log failures; many failures mean a bad schema or description.

## Key Takeaways
- Tool arguments are untrusted input.
- Validate first, execute second, and return errors the model can act on.
- Reuse one Pydantic model per tool for both schema and validation.

## Remember
Treat the model like an external client: validate every call.
