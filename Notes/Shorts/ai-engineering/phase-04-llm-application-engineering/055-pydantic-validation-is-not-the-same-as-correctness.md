# Pydantic Validation Is Not the Same as Correctness

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#55)
- **Why it matters:** A response can be perfectly shaped and still be wrong, and schema checks alone will not catch it.

## Overview
A schema checks shape, not truth. `{"age": 400}` passes an `int` check. Wrong but well-formed data would flow straight into your database unless you also check meaning.

## Diagram
```text
model JSON -> [1 schema: field? type? enum?] --fail--> retry
           -> [2 meaning: total > 0? ID exists? matches source?] --fail--> retry / human
           -> accept
```
*Passing the schema is only the first gate.*

## How It Works
- Schema validation: field exists, type correct, value in the allowed set.
- Semantic validation: sensible, consistent, supported by the source.
- Examples: amount in range, ID exists in your DB, quoted text appears in the source.
- Failures go to retry, fallback or human review.

## Example
```python
class Invoice(BaseModel):
    total: float
    @field_validator("total")
    @classmethod
    def positive(cls, v):
        if v <= 0: raise ValueError("total must be > 0")
        return v
```
- `total=-5` now raises. A wrong positive total still needs a check against the source.

## Watch Out
- Layer the checks: schema, business rules, grounding.
- "99% valid JSON" is not "99% accurate".

## Key Takeaways
- Valid shape is not correct content.
- Add business-rule and source checks after the schema.
- Log failures to find prompt problems.

## Remember
Valid shape does not mean correct content.
