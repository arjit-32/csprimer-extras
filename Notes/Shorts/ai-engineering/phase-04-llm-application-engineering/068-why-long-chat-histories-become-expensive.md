# Why Long Chat Histories Become Expensive

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#68)
- **Why it matters:** Chat APIs are stateless, so every turn resends the whole history and cost grows with each message.

## Overview
The model remembers nothing, so history must be resent every turn. Unmanaged, long conversations hit the context limit and costs balloon.

## Diagram
```text
turn 1: [m1]                          sends 1 unit
turn 2: [m1 m2]                       sends 2
turn 3: [m1 m2 m3]                    sends 3
turn 4: [m1 m2 m3 m4]                 sends 4
  ...
turn N: [m1 m2 m3 ........... mN]     sends N

total sent = 1 + 2 + ... + N  ~  N^2 / 2
```
*Each turn resends everything, so total cost grows with the square of the turns.*

## How It Works
- Turn 1 sends one message, turn 2 sends turns 1 and 2, turn N sends all N.
- Input tokens per turn grow linearly; the total over a conversation grows roughly with the square of the turns.
- Longer input also raises latency, and eventually older content must go to fit the context limit.
- Very long contexts can reduce accuracy because relevant details get diluted.
- Levers: truncate, summarise (#69), cache the prefix (#70), cap turns.

## Example
```python
per_turn = 200   # tokens added by each exchange
total = 0
for turn in range(1, 21):
    total += per_turn * turn   # input tokens resent this turn
print(total)
```

Output: `42000`. Turn 20 alone sends 4,000 tokens of history; 20 turns cost 42,000 input tokens, not 4,000. Output tokens and the system prompt are ignored for simplicity.

## Watch Out
- Track tokens per conversation, not only per request.
- Set a maximum conversation length or token cap.
- Retrieved documents often add more than chat text; do not resend stale ones every turn.
- Testing with 3-turn chats then launching to 60-turn users is a common mistake.

## Remember
A long chat is not one request, it is a growing bill.

## Script Overview
- **Hook:** "A chatbot costs cents at message one and dollars by message sixty. Why?"
  - Show: Face-to-camera, then the diagram revealed one turn at a time.
- **Point 1:** "The API is stateless, so every turn resends the whole conversation."
  - Show: Diagram: each turn row appearing in order.
- **Point 2:** "Total cost grows roughly with the square of the number of turns."
  - Show: Diagram: the total line at the bottom.
- **Point 3:** "Truncate, summarise, cache the prefix, or cap the length."
  - Show: Text overlay: the four levers as a list.
- **Example:** "At 200 tokens per exchange, 20 turns send 42,000 input tokens."
  - Show: Code block from Example and the printed output 42000.
- **Takeaway:** "A long chat is not one request, it is a growing bill."
  - Show: Face-to-camera with the Remember line as a text overlay.
