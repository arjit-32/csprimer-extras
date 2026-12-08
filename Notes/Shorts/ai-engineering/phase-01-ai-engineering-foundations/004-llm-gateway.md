# Why AI Applications Need an LLM Gateway

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#4)
- **Why it matters:** One controlled path to model providers gives you swapping, limits, logging and cost control in one place.

## Overview
If every part of your code calls a provider SDK directly, switching models or adding retries and cost tracking means editing dozens of places. A gateway is the single choke point where that cross-cutting logic lives.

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
- Your code sends a provider-neutral request (messages, model alias) to the gateway.
- The gateway maps the alias to a real provider and holds the API keys.
- It applies timeouts, retries, rate limits and budgets.
- It logs tokens, latency, cost and errors, and returns a normalized response.

## Example
```python
class LLMGateway:
    def __init__(self, providers, log):
        self.providers, self.log = providers, log
    def chat(self, messages, model="default"):
        reply = self.providers[model].complete(messages)  # retries go here
        self.log(model, len(messages))
        return reply
```
- Callers only know `gw.chat`; swapping providers changes one dict entry.

## Watch Out
- Start as a simple internal module; split into a service only when several teams need it.
- It adds a hop and a single point of failure, so keep it thin and add fallbacks.

## Key Takeaways
- One door to all providers means every rule applies to every call.
- Callers never see provider SDKs, so switching models is cheap.
- Keys, budgets and logs live in one place.

## Remember
A gateway is the one door to model providers, so every rule applies to every call.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [ComputingForGeeks: LiteLLM proxy gateway diagram (clients, key check, cache, routing to providers)](https://computingforgeeks.com/litellm-proxy-llm-gateway/) · credit: ComputingForGeeks
