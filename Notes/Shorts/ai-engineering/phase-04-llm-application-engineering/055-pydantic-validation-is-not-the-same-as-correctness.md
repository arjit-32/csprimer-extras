# Pydantic Validation Is Not the Same as Correctness

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#55)
- **Why it matters:** A response can be perfectly shaped and still be wrong, and schema checks alone will not catch it.

## Overview
Schemas check types and shape; they cannot check truth, plausibility or business rules. Without semantic checks, wrong-but-well-formed data flows into your database. A form can have a number in the age box and still say the age is 400.

## Diagram
```text
model output (JSON)
   |
   v
+-----------------------+  fail --> reject / retry
| 1. Schema check       |
|    field? type? enum? |
+-----------+-----------+
            | pass
            v
+-----------------------+  fail --> retry / fallback / human review
| 2. Semantic check     |
|    total > 0? ID in   |
|    DB? matches source?|
+-----------+-----------+
            v  accept
```
*Passing the schema is only the first gate; meaning is checked second.*

## How It Works
- **Schema validation:** field exists, type is right, value is in an allowed set.
- **Semantic validation:** is the value sensible, consistent and supported by the source?
- Examples: date in the past, amount within range, ID exists in your DB, quoted text appears in the source, fields agree with each other.
- Pydantic validators can hold simple business rules; lookups against your own data are done in your code.
- Failed semantic checks go to retry, fallback or human review.

## Example
```python
from pydantic import BaseModel, field_validator

class Invoice(BaseModel):
    total: float
    currency: str

    @field_validator("total")
    @classmethod
    def positive(cls, v):
        if v <= 0: raise ValueError("total must be > 0")
        return v

Invoice(total=-5, currency="USD")  # raises ValidationError
```
`total: float` accepts -5 by type alone, so the validator adds a business rule. A model could still return the wrong positive total, which only a check against the source can reveal.

## Watch Out
- Layer checks: schema, business rules, grounding against the source.
- For factual claims, verify against retrieved text (Phase 5).
- Log validation failures to find prompt problems.
- Common mistake: reporting 99% valid JSON as 99% accuracy.

## Remember
Valid shape does not mean correct content, so validate meaning as well as structure.

## Script Overview
- **Hook:** "The JSON was perfect, and the invoice total was still wrong."
  - Show: face-to-camera with a valid JSON snippet showing a wrong total.
- **Point 1:** "Schemas check shape and type, not truth."
  - Show: the Diagram's first gate.
- **Point 2:** "Add business rules and checks against the source."
  - Show: the Diagram's second gate.
- **Point 3:** "Route failures to retry, fallback or human review."
  - Show: the Diagram's fail arrows.
- **Example:** "A validator rejects a negative total that a float type accepts."
  - Show: the code block and the raised error in a terminal.
- **Takeaway:** "Valid shape is not correct content."
  - Show: face-to-camera with the Remember line overlaid.
