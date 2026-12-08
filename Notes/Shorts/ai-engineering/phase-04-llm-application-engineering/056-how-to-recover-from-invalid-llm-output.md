# How to Recover from Invalid LLM Output

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#56)
- **Why it matters:** Models sometimes return broken or wrong-shaped output, and production code needs a plan instead of a crash.

## Overview
Models sometimes return truncated JSON, wrong fields or extra text. Recovery means validating every response and, on failure, telling the model what was wrong and retrying a few times, then failing safely.

## Diagram
```text
call -> validate --ok--> return
          |fail
      cheap repair (strip fences)? --ok--> return
          |fail
      tries left? --yes--> append error, call again
          |no
      safe default / other model / human
```
*A bounded retry loop with a final failure path.*

## How It Works
- Optionally repair cheaply first (strip markdown fences, extract the JSON block).
- Otherwise retry with the validation error appended.
- Cap attempts at 2 or 3: each costs money and latency.
- Check the finish reason: output cut off at the token limit needs a bigger limit, not the same call again.

## Example
```python
for _ in range(3):
    raw = call(msg)
    try: return validate(raw)
    except ValueError as e:
        msg = f"Invalid output: {e}. Return valid JSON only."
raise RuntimeError("giving up")
```

## Watch Out
- Track retry rate per prompt; a rising rate signals a regression.
- Never loop unbounded or silently return partial data.

## Key Takeaways
- Validate every response.
- Feed the error back, a few times only.
- Always have a safe final path.

## Remember
Validate, retry with the error a few times, then fail safely.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Instructor docs: retry mechanisms, validation errors fed back to the model](https://python.useinstructor.com/learning/validation/retry_mechanisms/) · credit: Instructor
