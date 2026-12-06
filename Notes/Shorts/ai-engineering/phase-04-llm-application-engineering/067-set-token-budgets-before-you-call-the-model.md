# Set Token Budgets Before You Call the Model

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#67)
- **Why it matters:** A budget turns cost and context-limit surprises into decisions you make up front.

## Overview
The context window is finite, and every token costs money and time. Without budgets, one large document or long chat can overflow the window or cause a huge bill.

## Diagram
```text
|<---------------- context limit (e.g. 8000) ---------------->|
+--------+---------+-----------+------------+----------------+
| system | history |   docs    | user input | output reserve |
|  ~400  |  cap    |   cap     |    cap     |      500       |
+--------+---------+-----------+------------+----------------+
 count input tokens first; over budget --> trim or reject
```
*Input parts and the reserved output share one context window.*

## How It Works
- Know the model's context limit, shared by input and output.
- Reserve output tokens first (the max output setting).
- Split the rest: system prompt (fixed), history (cap), retrieved context (cap), user input (cap).
- Count tokens before sending with a tokenizer or reliable estimate.
- If over budget: trim history, drop lowest-ranked documents, or reject oversized input clearly. Add per-user and per-day budgets against abuse.

## Example
```python
LIMIT, OUT = 8000, 500
BUDGET = {"system": 400, "history": 2000, "docs": 4000}  # input parts

def fits(counts: dict) -> bool:
    return sum(counts.values()) + OUT <= LIMIT

print(fits({"system": 380, "history": 1900, "docs": 3900}))
```

Output: `True` (6180 input plus 500 output is under 8000). Real code would count tokens with the model's tokenizer.

## Watch Out
- Trim the least valuable content, not simply the oldest.
- Enforce a max output limit on every call.
- Token counts differ between tokenizers, so leave a safety margin.
- Do not learn about the limit from a provider error in production.

## Remember
Budget your tokens up front, or the provider will do it for you with an error.

## Script Overview
- **Hook:** "A user pastes a 400-page PDF. Does your app fail, or send a huge bill?"
  - Show: Face-to-camera, then a terminal showing a context-length error.
- **Point 1:** "Reserve output tokens first, then split the rest of the window by part."
  - Show: Diagram: the output reserve box, then the others.
- **Point 2:** "Count tokens before sending. Trim the least valuable content, or reject clearly."
  - Show: Diagram: the bottom line.
- **Point 3:** "Leave a safety margin and add per-user daily limits."
  - Show: Text overlay: 'Margin + per-user budget'.
- **Example:** "A fits check sums the parts plus output and compares with the limit."
  - Show: Code block from Example, with the printed True.
- **Takeaway:** "Budget your tokens up front, or the provider will do it for you with an error."
  - Show: Face-to-camera with the Remember line as a text overlay.
