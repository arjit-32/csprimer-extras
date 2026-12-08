# Why Build a Provider-Agnostic LLM Client?

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#47)
- **Why it matters:** Models, prices and outages change fast; an abstraction layer keeps a provider switch from touching the whole app.

## Overview
Every provider has its own request format, SDK and errors. A provider-agnostic client is like a repository layer for a database: your app asks to "complete this chat" and an adapter translates.

## Diagram
```text
app code --> LLMClient (your interface) -+-> OpenAI adapter
                                          +-> Anthropic adapter
                                          +-> Bedrock adapter
                                          `-> FakeClient (tests)
```
*The app depends on your interface, each provider is an adapter behind it.*

## How It Works
- Define your own request and response types (messages, text, usage, finish reason).
- One adapter per provider converts to and from the provider format.
- Normalise errors (rate limit, timeout, bad request) into your own exceptions.
- App code never imports a provider SDK.

## Example
```python
class LLMClient(Protocol):
    def complete(self, messages: list[dict], max_tokens: int) -> str: ...

class FakeClient:
    def complete(self, messages, max_tokens): return "stub answer"
```
- `answer(client, q)` works with a real adapter or the fake, unchanged. It also makes tests free.

## Watch Out
- Keep the interface small; do not hide useful provider features behind a lowest common denominator.
- One provider only? A thin wrapper is enough, not a framework.

## Key Takeaways
- Depend on your own small interface.
- Providers become adapters, so switching is not a rewrite.
- Fallbacks, routing and test fakes all plug into the same seam.

## Remember
Depend on your interface, not on a provider.
