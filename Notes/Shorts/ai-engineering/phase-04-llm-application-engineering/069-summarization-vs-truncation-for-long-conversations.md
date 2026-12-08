# Summarization vs Truncation for Long Conversations

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#69)
- **Why it matters:** Both shrink context, but they trade off differently between cost, fidelity and complexity.

## Overview
History must fit the budget, so something goes. Truncation drops the oldest messages. Summarisation replaces them with a recap, which keeps more but can miss or distort details.

## Diagram
```text
Truncation:    [ dropped ][ last N messages ]
Summarisation: [ summary of older ][ last N messages ]
Hybrid: [ system + pinned facts ][ summary of middle ][ recent turns ]
```
*Three ways to fit history into the budget.*

## How It Works
- Truncation: simple, cheap, predictable, but loses early facts like the user's goal.
- Summarisation: a model condenses older turns into a running summary. It costs an extra call.
- Tell the summariser what to keep: decisions, names, constraints.
- Hybrid: pin key facts, summarise the middle, keep recent turns verbatim.

## Example
```python
def build_history(messages, summary, keep=4):
    head = [{"role": "system", "content": f"Summary so far: {summary}"}]
    return head + messages[-keep:]
```
- Truncation alone would be `messages[-keep:]` with no summary line.

## Watch Out
- Test with conversations where an early detail is needed later.
- Keep the originals in storage and do not summarise a summary repeatedly.

## Key Takeaways
- Truncation forgets, summarisation compresses.
- Hybrid is the usual production answer.
- Store must-keep facts as structured memory.

## Remember
Truncation forgets, summarisation compresses; pick the risk you can live with.
