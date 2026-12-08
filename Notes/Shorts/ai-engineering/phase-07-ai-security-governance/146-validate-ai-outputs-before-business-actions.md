# Validate AI Outputs Before Business Actions

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#146)
- **Why it matters:** Model output is untrusted text; acting on it without checks lets errors and attacks become real transactions.

## Overview
A model may hallucinate an order ID, propose a refund ten times the allowed amount, or be steered by an injection. If its output flows straight into a payment or database write, mistakes become incidents. Treat the model like an untrusted intern filling out a form.

## Diagram
```text
model output (untrusted)
        |
        v
+-------------------+   fail   +---------------------------+
| 1 Parse strictly  |--------->|                           |
| (JSON schema)     |          |  reject / bounded retry / |
+---------+---------+          |  escalate to human        |
          v                    |                           |
| 2 Types + ranges  |--------->|                           |
          v                    |                           |
| 3 Business rules  |--------->|                           |
| 4 Re-check authz  |--------->+---------------------------+
          v pass
   business action
```
*Model output passes four gates before it can touch real systems.*

## How It Works
- Force structured output (JSON matching a schema) and parse strictly; reject malformed output rather than guessing.
- Validate types and ranges: amounts positive and under limits, enums from allowed lists, IDs that exist in your database.
- Apply business rules the model cannot be trusted with: refund limits, eligibility, duplicates, rate limits.
- Re-run authorization for the acting user (#139).
- On failure, return a clear error, optionally allow bounded retries, or escalate to a human.

## Example
Output: `rejected: amount over limit`. Schema checks catch shape and range; rules needing data (does the order exist, is it the caller's) still need a database check afterwards.

```python
from pydantic import BaseModel, Field, ValidationError

class Refund(BaseModel):
    order_id: int
    amount: float = Field(gt=0, le=100)   # business limit

try:
    Refund.model_validate_json('{"order_id": 55, "amount": 5000}')
except ValidationError:
    print("rejected: amount over limit")
```

## Watch Out
- Keep validation deterministic and in code, not another LLM call, for money-moving or destructive actions.
- Log rejected outputs; a spike signals prompt regressions or attacks.
- Bound retries so a bad model cannot loop on your API.
- Common mistake: validating format but not business meaning (valid JSON, wrong customer).

## Remember
Never act on model output until code has validated its shape, values and permission.

## Script Overview
- **Hook:** "The model proposes a refund of five thousand dollars. Do you just run it?"
  - Show: Face-to-camera, then a JSON refund payload on screen.
- **Point 1:** "Treat the model like an untrusted intern filling out a form."
  - Show: Text overlay: 'untrusted intern'.
- **Point 2:** "Force structured output, parse strictly, and check types and ranges."
  - Show: The Diagram, highlighting gates 1 and 2.
- **Point 3:** "Then apply business rules and re-check authorization before acting."
  - Show: The Diagram, highlighting gates 3 and 4 and the reject box.
- **Example:** "A refund over the 100 limit is rejected by the schema."
  - Show: The Pydantic code block and its printed output.
- **Takeaway:** "Never act on model output until code validates shape, values and permission."
  - Show: Face-to-camera with the Remember line as a text overlay.
