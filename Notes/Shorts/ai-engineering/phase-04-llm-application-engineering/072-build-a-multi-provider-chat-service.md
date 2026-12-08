# Build a Multi-Provider Chat Service

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#72)
- **Why it matters:** It combines abstraction, routing, fallback and cost tracking into one backend, which is how real teams run LLMs.

## Overview
Single-provider apps are exposed to outages, limits and price changes. A multi-provider service lets you route, fail over and compare.

## Diagram
```text
POST /chat
   |
   v
+------+   +----------+   +--------+   +---------------------+
| auth |-->| context  |-->| router |-->| adapters, timeouts  |
|      |   | + budget |   |        |   | primary -> backup   |
+------+   +----------+   +--------+   +----------+----------+
                                                  |
                          stream to client <------+
                                                  |
                    save tokens, cost, provider, latency
```
*A request passes through each layer built earlier in this phase.*

## How It Works
- API layer authenticates, validates input and creates or loads the conversation; a context builder applies budgets and trimming.
- A router picks the model by task, cost and health.
- Provider adapters (#47) add timeouts, retries and a circuit breaker; a fallback chain (#65) logs which provider answered.
- Stream to the client with cancellation handling (#60, #61).
- Persist usage: tokens, cost, latency, provider, errors. Models, limits and keys come from config and a secrets store.

## Example
A request flow, not full code:

```
POST /chat
  -> auth + input validation
  -> load history, trim to budget
  -> router.pick(task) -> [primary, backup]
  -> try primary (timeout, retry) -> on transient failure try backup
  -> stream tokens to client
  -> save message, tokens, cost, provider used
```

Each step maps to an earlier topic, and the saved record answers: which provider, how much, how slow.

## Watch Out
- Normalise errors and usage across providers early.
- Per-provider health and a circuit breaker prevent slow cascading failures.
- Keep keys in a secrets manager and rotate them.
- Adding providers without eval coverage for each is a common mistake.

## Remember
One backend, many providers, and a record of every choice it made.

## Script Overview
- **Hook:** "One provider means you are one outage away from downtime. What is the alternative?"
  - Show: Face-to-camera, then the diagram of the full request path.
- **Point 1:** "Layers: API, context builder, router, adapters, fallback, streaming and persistence."
  - Show: Diagram: trace the path with a highlighter.
- **Point 2:** "Normalise errors and usage so every provider looks the same to your code."
  - Show: Text overlay: 'One error type, one usage format'.
- **Point 3:** "Record provider, tokens, cost and latency on every request."
  - Show: Diagram: the bottom save line.
- **Example:** "The request flow runs from auth through primary, backup, streaming and save."
  - Show: The request-flow block from Example, line by line.
- **Takeaway:** "One backend, many providers, and a record of every choice it made."
  - Show: Face-to-camera with the Remember line as a text overlay.
