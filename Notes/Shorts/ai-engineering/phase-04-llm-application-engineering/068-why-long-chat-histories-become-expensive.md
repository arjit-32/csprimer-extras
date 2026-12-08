# Why Long Chat Histories Become Expensive

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#68)
- **Why it matters:** Chat APIs are stateless, so every turn resends the whole history and cost grows with each message.

## Overview
The model remembers nothing, so every turn resends the whole history. A long chat is not one request, it is a growing bill.

## Diagram
```text
turn 1: [m1]            sends 1
turn 2: [m1 m2]         sends 2
turn 3: [m1 m2 m3]      sends 3
turn N: [m1 ... mN]     sends N
total = 1 + 2 + ... + N  ~  N^2 / 2
```
*Each turn resends everything, so total cost grows with the square of turns.*

## How It Works
- Input per turn grows linearly, so the total grows roughly with the square of the turns.
- Longer input also adds latency and eventually hits the context limit.
- Very long contexts can dilute relevant details and hurt accuracy.
- Levers: truncate, summarise, cache the prefix, cap turns.

## Example
```python
total = sum(200 * turn for turn in range(1, 21))   # 200 tokens per exchange
print(total)   # 42000
```
- 20 turns cost 42,000 input tokens, not 4,000. Turn 20 alone sends 4,000. (Output and system prompt ignored.)

## Watch Out
- Track tokens per conversation, not only per request.
- Testing with 3-turn chats then launching to 60-turn users is the classic mistake.

## Key Takeaways
- History is resent every turn.
- Cost per conversation grows roughly quadratically.
- Cap, trim, summarise or cache.

## Remember
A long chat is not one request, it is a growing bill.
