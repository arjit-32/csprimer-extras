# Validate AI Outputs Before Business Actions

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#146)
- **Why it matters:** Model output is untrusted text; acting on it without checks lets errors and attacks become real transactions.

## Overview
A model may hallucinate an order ID, propose a refund far over the limit, or be steered by an injection. Treat it like an untrusted intern filling out a form: check the form before anything is paid.

## Diagram
```text
model output (untrusted)
  -> 1 parse strictly (schema)
  -> 2 types + ranges
  -> 3 business rules
  -> 4 re-check authorization
  -> business action
any failure -> reject / bounded retry / human
```
*Output passes four gates before it touches real systems.*

## How It Works
- Force structured output and parse strictly. Reject malformed output rather than guessing.
- Validate types and ranges, and that IDs exist in your database.
- Apply business rules: refund limits, eligibility, duplicates.
- Re-run authorization for the acting user. On failure, return an error, retry a bounded number of times, or escalate.

## Example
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
- The schema catches shape and range. Whether the order exists and belongs to the caller still needs a database check.

## Watch Out
- Keep validation deterministic and in code, not another LLM call, for money or destructive actions.
- Valid JSON is not valid business meaning: right format, wrong customer.

## Key Takeaways
- Model output is a proposal, not a command.
- Validate shape, values and permission.
- Log rejections; a spike signals a regression or attack.

## Remember
Never act on model output until code has validated its shape, values and permission.
