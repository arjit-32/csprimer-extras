# Build a Production-Ready AI Assistant API

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#75)
- **Why it matters:** It ties all of Phase 4 into one service, showing what separates a demo from something you can run and support.

## Overview
A demo is one call in a notebook. Production needs auth, limits, reliability, cost control, storage and visibility; without them you get outages, bills and security holes.

## Diagram
```text
request
   v
+-----------------------------------------------+
| auth + rate limit + validation                |
| history + token budget + stable prefix        |
| router -> adapter -> retry/timeout -> fallback|
| validated output, bounded tools, streaming    |
+-----------------------------------------------+
   v
 save turn + log tokens, cost, model, prompt version
```
*The model call is one small part of a production endpoint.*

## How It Works
- Endpoint: authenticated, input-validated, with size limits and per-user rate limits.
- Context: stored history, token budgets, trimming or summaries, a stable prefix for caching.
- Model layer: provider abstraction, routing, timeouts, retries with backoff, fallback.
- Output and tools: structured, validated, recoverable; tools allowlisted, authorised as the user, bounded loop; streaming with cancellation.
- Observability, tests (fakes for CI, evals for quality), and config and secrets kept outside the code.

## Example
A minimal endpoint shape, with stand-ins for everything above:

```python
@app.post("/chat")
async def chat(req: ChatRequest, user=Depends(auth)):
    check_rate_limit(user)
    history = load_history(req.conversation_id, user.id)
    messages = fit_budget(history, req.message)
    answer = await llm.complete(messages, max_tokens=500)  # abstraction
    save_turn(req.conversation_id, user.id, req.message, answer)
    return {"answer": answer.text}
```

Each helper hides a topic from this phase, and the structure stays the same as features are added.

## Watch Out
- Define SLOs for latency and error rate, and alerts for cost spikes.
- Add a kill switch and per-feature budgets.
- Run evals before every prompt or model change, and plan for privacy: redaction, retention, access control.
- Shipping without logs of tokens, model and prompt version is a common mistake.

## Remember
A demo makes one call; production surrounds that call with everything that keeps it safe, cheap and visible.

## Script Overview
- **Hook:** "Your demo works in a notebook. What stops it failing in production?"
  - Show: Face-to-camera holding a laptop showing a notebook cell, then a cut to the diagram.
- **Point 1:** "Auth, rate limits and validation protect the endpoint."
  - Show: Diagram: the first line in the box.
- **Point 2:** "Budgets, routing, retries and fallback keep it reliable and affordable."
  - Show: Diagram: the middle lines.
- **Point 3:** "Log tokens, model, prompt version and cost on every request."
  - Show: Diagram: the final save line.
- **Example:** "A chat endpoint whose helper functions each hide one Phase 4 topic."
  - Show: Code block from Example, naming each helper's topic as an overlay.
- **Takeaway:** "A demo makes one call; production surrounds that call with everything that keeps it safe, cheap and visible."
  - Show: Face-to-camera with the Remember line as a text overlay.
