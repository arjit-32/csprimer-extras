# Set Token Budgets Before You Call the Model

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#67)
- **Why it matters:** A budget turns cost and context-limit surprises into decisions you make up front.

## Overview
The context window is finite, and every token costs money and time. A token budget decides in advance how much each part may use, so one huge document cannot overflow the window or the bill.

## Diagram
```text
|<-------------- context limit (8000) -------------->|
| system ~400 | history cap | docs cap | user cap | output 500 |
count input first; over budget -> trim or reject
```
*Input parts and reserved output share one window.*

## How It Works
- The limit covers input plus output together.
- Reserve output first (your max output setting), then split the rest.
- Count tokens before sending, with the model's tokenizer.
- Over budget: trim history, drop the lowest-ranked docs, or reject oversized input clearly.

## Example
```python
LIMIT, OUT = 8000, 500
def fits(counts): return sum(counts.values()) + OUT <= LIMIT
fits({"system": 380, "history": 1900, "docs": 3900})   # True (6180 + 500)
```

## Watch Out
- Trim the least valuable content, not simply the oldest. Leave a margin, since tokenizers differ.
- Enforce a max output limit on every call.

## Key Takeaways
- Budget tokens before every call.
- Reserve output, then cap each input part.
- Never learn about the limit from a production error.

## Remember
Budget your tokens up front, or the provider will do it for you with an error.
