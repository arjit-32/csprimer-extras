# Summarization vs Truncation for Long Conversations

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#69)
- **Why it matters:** Both shrink context, but they trade off differently between cost, fidelity and complexity.

## Overview
History must fit the budget, so something has to go. Truncation tears out the oldest pages; summarisation replaces them with a recap, which is richer but could miss or alter details.

## Diagram
```text
Truncation:     [ ...dropped... ][ last N messages ]

Summarisation:  [ summary of older ][ last N messages ]

Hybrid: [ system + pinned facts ][ summary of middle ][ recent turns ]
            always kept            one extra call       verbatim
```
*Three ways to fit history into the budget.*

## How It Works
- Truncation keeps the last N messages or tokens: simple, cheap, predictable, but loses early facts like the user's goal.
- Summarisation asks a model to condense older messages into a running summary, kept alongside recent messages.
- Summaries cost an extra call and can drop or distort details, so instruct what to keep: decisions, names, constraints.
- Hybrid: keep system prompt and pinned facts, summarise the middle, keep recent turns verbatim.
- Summarise at thresholds or in the background, not every turn; store must-keep facts (IDs, preferences) as structured memory.

## Example
```python
def build_history(messages, summary, keep=4):
    recent = messages[-keep:]
    head = [{"role": "system", "content": f"Summary so far: {summary}"}]
    return head + recent
```

Older messages are replaced by `summary` and the last 4 stay word for word. Truncation alone would be `messages[-keep:]` with no summary line.

## Watch Out
- Truncation suits simple support chats; summarisation suits chats where early context matters.
- Test summaries on conversations where an early detail is needed later.
- Summarisation cost is usually repaid by smaller later prompts in long chats.
- Keep original messages in storage, and do not summarise a summary repeatedly.

## Remember
Truncation forgets, summarisation compresses; choose which risk you can live with.

## Script Overview
- **Hook:** "Your chat outgrew the context window. Do you cut it or condense it?"
  - Show: Face-to-camera, then a long chat transcript scrolling off screen.
- **Point 1:** "Truncation is cheap and predictable, but can lose the user's original goal."
  - Show: Diagram: the first row with the dropped part.
- **Point 2:** "Summarisation keeps the gist, but costs a call and can distort details."
  - Show: Diagram: the second row.
- **Point 3:** "A hybrid keeps pinned facts, summarises the middle and keeps recent turns."
  - Show: Diagram: the hybrid row.
- **Example:** "Last four messages plus a system line holding the running summary."
  - Show: Code block from Example, highlighting messages[-keep:] and the summary line.
- **Takeaway:** "Truncation forgets, summarisation compresses; choose which risk you can live with."
  - Show: Face-to-camera with the Remember line as a text overlay.
