# Build a Production-Ready AI Assistant API

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#75)
- **Why it matters:** It ties all of Phase 4 into one service, showing what separates a demo from something you can run and support.

## Overview
A demo is one call in a notebook. A production assistant API wraps that call with auth, limits, reliability, cost control, storage and visibility.

## Diagram
```text
request
 -> auth + rate limit + validation
 -> history + token budget + stable prefix
 -> router -> adapter -> retry/timeout -> fallback
 -> validated output, bounded tools, streaming
 -> save turn, log tokens, cost, model, prompt version
```
*The model call is one small part of the endpoint.*

## How It Works
- Endpoint: authenticated, validated, size-limited, rate-limited per user.
- Context: stored history, token budgets, trimming, stable prefix for caching.
- Model layer: provider abstraction, routing, timeouts, backoff, fallback.
- Output and tools: validated, recoverable, allowlisted, bounded. Config and secrets stay outside the code.

## Example
```python
@app.post("/chat")
async def chat(req: ChatRequest, user=Depends(auth)):
    check_rate_limit(user)
    messages = fit_budget(load_history(req.conversation_id, user.id), req.message)
    answer = await llm.complete(messages, max_tokens=500)
    save_turn(req.conversation_id, user.id, req.message, answer)
    return {"answer": answer.text}
```
- Each helper hides one topic from this phase.

## Watch Out
- Log tokens, model and prompt version on every call, with alerts on cost spikes.
- Add a kill switch, and run evals before every prompt or model change.

## Key Takeaways
- The model call is the small part.
- Everything around it keeps it safe, cheap and visible.
- Ship with logs, budgets and a kill switch.

## Remember
A demo makes one call; production surrounds it with everything that keeps it safe, cheap and visible.
