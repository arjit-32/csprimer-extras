# Why Build a Provider-Agnostic LLM Client?

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#47)
- **Why it matters:** Models, prices and outages change fast; an abstraction layer keeps a provider switch from touching the whole app.

## Overview
Each provider has its own request format, SDK, errors and limits. Without an abstraction, switching models, adding a fallback or testing means editing every call site. A provider-agnostic client is like a database repository layer: your app asks to "complete this chat" and an adapter translates.

## Diagram
```text
+-----------+      +-----------------+      +------------------+
| app code  | ---> | LLMClient       | -+-> | OpenAI adapter   |
| answer()  |      | (your interface)|  |   +------------------+
+-----------+      +-----------------+  +-> | Anthropic adapter|
                                        |   +------------------+
   your request / response / errors     +-> | Bedrock adapter  |
                                        |   +------------------+
                                        `-> | FakeClient (test)|
                                            +------------------+
```
*The app depends on your interface; each provider is an adapter behind it.*

## How It Works
- Define your own request type (messages, max tokens, temperature) and response type (text, usage, finish reason).
- Write one adapter per provider that converts your types to the provider format and back.
- Normalise errors (rate limit, timeout, bad request) into your own exceptions.
- Application code depends only on the interface, never on a provider SDK.
- Keep the interface small; expose provider-only features as optional extras.

## Example
```python
from typing import Protocol

class LLMClient(Protocol):
    def complete(self, messages: list[dict], max_tokens: int) -> str: ...

class FakeClient:
    def complete(self, messages, max_tokens):
        return "stub answer"

def answer(client: LLMClient, q: str) -> str:
    return client.complete([{"role": "user", "content": q}], 200)

print(answer(FakeClient(), "Leave policy?"))  # stub answer
```
`answer` only knows the interface, so a real adapter or a fake drops in unchanged. This also makes testing without the real API easy (#73).

## Watch Out
- It pays off when you need fallbacks, routing by cost, or A/B tests across models.
- Do not over-abstract: a lowest-common-denominator interface can hide useful provider features.
- Normalise usage and error types, otherwise retry and cost code branches per provider.
- Common mistake: leaking provider-specific response objects into business logic. If you only use one provider, a thin wrapper is enough; do not build a framework.

## Remember
Depend on your own small interface so a provider is an adapter, not a rewrite.

## Script Overview
- **Hook:** "Your provider changes pricing next month; how many files do you edit?"
  - Show: face-to-camera with a grep result of many call sites.
- **Point 1:** "Define your own request, response and error types."
  - Show: the Diagram's middle box.
- **Point 2:** "One adapter per provider translates to and from them."
  - Show: the Diagram's list of adapters.
- **Point 3:** "Keep the interface small; do not hide useful features or build a framework."
  - Show: text overlay: small interface, optional extras.
- **Example:** "A FakeClient swaps in for a real one without changing answer()."
  - Show: the code block and its printed output.
- **Takeaway:** "A provider should be an adapter, not a rewrite."
  - Show: face-to-camera with the Remember line overlaid.
