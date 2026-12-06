# Design an AI System That Can Recover from Failure

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#197)
- **Why it matters:** Model providers, vector stores and networks fail; a good AI system degrades gracefully instead of breaking.

## Overview
An AI request depends on a provider, retrieval store, tools, queue and database, and any can be slow or down. Without planned failure behaviour one outage becomes a full outage, or a silently wrong answer. Plan A, plan B and a safe stop, decided in advance.

## Diagram
```text
 Request
   |
   v
 Primary model --fail--> Secondary model --fail--> Cached answer
                                                              |fails
   (timeouts, backoff, circuit breaker on each step)          v
                                                       Clear message
                                                              |
                                                              v
                                                    Non-AI workflow
```
*A planned ladder of fallbacks, ending in an honest error or the old workflow.*

## How It Works
- List dependencies and for each: how it fails (down, slow, wrong) and what the user should experience.
- Use timeouts, bounded retries with backoff and circuit breakers to stop hammering a sick dependency.
- Fallbacks: second model or provider, smaller model, cached answer, retrieval-only results or a clear message.
- Make long work durable: queues, idempotent jobs and checkpoints so work resumes after crashes.
- Degrade honestly, tell users when context was unavailable, keep a kill switch, and practise with failure injection and game days.

## Example
- **Primary model slow or down**: Fall back to secondary model
- **Vector store down**: Say search is unavailable; do not answer from memory as company fact
- **Tool timeout**: Answer without it and state what is missing
- **Queue backlog**: Show queued status, estimated wait
- **Everything down**: Fall back to the non-AI workflow

## Watch Out
- Test fallbacks regularly; an untested fallback often fails when needed.
- Fallback models may behave differently, so evaluate them too.
- Alert on fallback rate; silent fallback hides degraded quality.
- Retry storms can overload a recovering dependency, and a wrong-but-confident answer is worse than a clear error.

## Remember
Decide in advance how each dependency failure degrades, and prefer an honest error to a confident wrong answer.

## Script Overview
- **Hook:** "When your model provider goes down, what does your app do?"
  - Show: face-to-camera with a text overlay: provider down
- **Point 1:** "List each dependency and how it can fail: down, slow or wrong."
  - Show: text overlay: dependency list with three failure modes
- **Point 2:** "Use timeouts, backoff, circuit breakers and fallbacks."
  - Show: the diagram, highlighting the breaker note
- **Point 3:** "Degrade honestly, alert on fallbacks, and test the plans."
  - Show: text overlay: honest message, fallback-rate alert
- **Example:** "A ladder from secondary model down to the non-AI workflow."
  - Show: the diagram, walking down the ladder step by step
- **Takeaway:** "Plan failure behaviour; honest errors beat confident wrong answers."
  - Show: face-to-camera with the Remember line as text overlay
