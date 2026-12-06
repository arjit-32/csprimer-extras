# Why AI Applications Need an LLM Gateway

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#4)
- **Why it matters:** One controlled path to model providers gives you swapping, limits, logging and cost control in one place.

## Overview
If every part of your code calls a provider SDK directly, switching models, adding retries, tracking cost or enforcing limits means editing dozens of places, and some get missed. A gateway is the single choke point where that cross-cutting logic lives.

## Diagram
```text
+-----------+
| service A |--+
+-----------+  |    +------------------+    +----------+
+-----------+  +--->|   LLM gateway    |--->| Provider1|
| service B |------>| keys, retries,   |    +----------+
+-----------+  +--->| limits, budgets, |    +----------+
+-----------+  |    | logging          |--->| Provider2|
| service C |--+    +------------------+    +----------+
+-----------+
```
*All model traffic passes through one controlled door.*

## How It Works
- Your code sends a provider-neutral request (messages, model alias, limits) to the gateway.
- The gateway maps the alias to a real provider and model, and holds the API keys.
- It applies timeouts, retries, rate limits and budgets.
- It records tokens, latency, cost and errors for every call.
- It returns a normalized response; it can be a small module, a separate service, or a hosted/open-source product.

## Example
```python
class LLMGateway:
    def __init__(self, providers, log):
        self.providers, self.log = providers, log
    def chat(self, messages, model="default"):
        provider = self.providers[model]
        reply = provider.complete(messages)   # retries/timeouts go here
        self.log(model, len(messages))
        return reply

gw = LLMGateway({"default": FakeProvider()}, print)
print(gw.chat([{"role": "user", "content": "Hi"}]))
```
Callers only know `gw.chat`; swapping providers changes one dict entry.

## Watch Out
- Start as a simple internal module; split into a service only when several teams need it.
- A gateway adds a hop, so keep it thin; it is also a single point of failure without health checks or fallback.
- Common mistake: leaking provider-specific features everywhere so the abstraction does nothing.
- Centralizing keys means fewer places for secrets to leak.

## Remember
A gateway is the one door to model providers, so every rule applies to every call.

## Script Overview
- **Hook:** "What if swapping your LLM provider took one line, not fifty?"
  - Show: Face-to-camera, then text overlay: one dict entry changed.
- **Point 1:** "Route every model call through one gateway."
  - Show: The diagram, services on the left all pointing into one box.
- **Point 2:** "It holds keys, retries, rate limits, budgets and logging."
  - Show: Highlight the gateway box contents in the diagram.
- **Point 3:** "Callers get a normalized response and do not care who answered."
  - Show: Diagram, tracing the arrows to the two providers.
- **Example:** "A tiny gateway class where the provider is one dict entry."
  - Show: The LLMGateway code block, highlighting the providers dict.
- **Takeaway:** "One door to providers means every rule applies to every call."
  - Show: Face-to-camera, Remember line as a text overlay.
