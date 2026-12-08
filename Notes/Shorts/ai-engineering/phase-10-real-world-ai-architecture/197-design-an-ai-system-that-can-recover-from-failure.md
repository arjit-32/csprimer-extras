# Design an AI System That Can Recover from Failure

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#197)
- **Why it matters:** Model providers, vector stores and networks fail; a good AI system degrades gracefully instead of breaking.

## Overview
An AI request depends on a provider, a retrieval store, tools, a queue and a database, and any can be slow or down. Decide plan A, plan B and a safe stop in advance.

## Diagram
```text
 primary model --fail--> secondary model --fail--> cached answer
                                                      | fail
                                                      v
                              clear message / non-AI workflow
 (timeouts, backoff, circuit breaker on every step)
```
*A planned ladder of fallbacks ending in an honest error or the old workflow.*

## How It Works
- For each dependency, list how it fails (down, slow, wrong) and what the user should see.
- Use timeouts, bounded retries and circuit breakers so you stop hammering a sick dependency.
- Make long work durable with queues, idempotent jobs and checkpoints.
- Degrade honestly, keep a kill switch, and practise with failure injection.

## Example
```text
Primary model down   -> secondary model
Vector store down    -> "search unavailable", do not answer from memory
Tool timeout         -> answer, and say what is missing
Everything down      -> non-AI workflow
```

## Watch Out
- Test fallbacks regularly, and evaluate fallback models, since they behave differently.
- Alert on fallback rate. A silent fallback hides degraded quality.

## Key Takeaways
- Plan each dependency's failure before it happens.
- Prefer an honest error to a confident wrong answer.
- Untested fallbacks fail when needed.

## Remember
Decide in advance how each failure degrades.
