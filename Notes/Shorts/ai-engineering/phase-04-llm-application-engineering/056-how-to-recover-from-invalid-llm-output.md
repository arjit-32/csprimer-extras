# How to Recover from Invalid LLM Output

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#56)
- **Why it matters:** Models sometimes return broken or wrong-shaped output, and production code needs a plan instead of a crash.

## Overview
Even good models occasionally return truncated JSON, wrong fields or extra text, and without recovery one bad response becomes a 500 error or corrupt data. Treat it like a form that bounces back with "field X is invalid": tell the model what was wrong and let it retry, but only a few times.

## Diagram
```text
call model
   v
 parse + validate --ok--> return result
   |
  fail
   v
 cheap repair? (strip fences) --ok--> return result
   |
  fail
   v
 tries left? --yes--> append error message, call model again
   |
   no
   v
 safe default / other model / human review
```
*A bounded retry loop that always has a final failure path.*

## How It Works
- Parse and validate every response.
- On failure, optionally try a cheap repair first (strip markdown fences, extract the JSON block).
- If still invalid, retry with the error message appended so the model can correct itself.
- Limit attempts (often 2-3); each retry costs money and latency.
- If attempts run out, fall back to a safe default, a different model, or human review.
- Check the finish reason: output cut off by the token limit needs a bigger limit, not a retry of the same call.

## Example
```python
def get_valid(call, validate, tries=3):
    msg = None
    for _ in range(tries):
        raw = call(msg)
        try:
            return validate(raw)
        except ValueError as e:
            msg = f"Invalid output: {e}. Return valid JSON only."
    raise RuntimeError("giving up")
```
`call` takes the previous error message (or None), and the error text becomes feedback for the next attempt. The loop is bounded and always has a final failure path.

## Watch Out
- Track retry rate per prompt; a rising rate signals a prompt or model regression.
- Retries multiply cost and tail latency, so cap them and keep the timeout in mind.
- Lower temperature for structured tasks to reduce invalid output.
- Common mistake: unbounded retry loops or silently returning partial data.

## Remember
Validate, retry with the error a few times, then fail safely instead of crashing or guessing.

## Script Overview
- **Hook:** "One malformed response should not become a 500 error."
  - Show: face-to-camera with a 500 error text overlay.
- **Point 1:** "Validate every response, trying a cheap repair first."
  - Show: the Diagram's top two steps.
- **Point 2:** "Retry with the error message appended, capped at two or three tries."
  - Show: the Diagram's retry branch.
- **Point 3:** "After that, fall back to a default, another model or human review."
  - Show: the Diagram's final box.
- **Example:** "A bounded loop feeds each validation error back into the next call."
  - Show: the code block, highlighting tries and msg.
- **Takeaway:** "Retry briefly, then fail safely."
  - Show: face-to-camera with the Remember line overlaid.
