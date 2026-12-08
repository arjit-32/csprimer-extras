# Your First LLM API Integration

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#46)
- **Why it matters:** Every AI feature starts with one HTTP call to a model; getting it right sets the base for everything else.

## Overview
An LLM API turns "generate text" into a normal HTTP call. It is a stateless remote function: you send messages and settings, and you get back text plus token usage.

## Diagram
```text
your backend --POST: model, messages, max_tokens--> LLM API
             <-- text, finish reason, token usage --
(API key stays server side. Next turn? Resend earlier messages.)
```
*One stateless request and response.*

## How It Works
- Request: model name, a list of messages (role + content), and settings such as `max_tokens`.
- Response: text, a finish reason (done vs hit the token limit) and input/output token counts.
- Stateless: to continue a chat, you resend the earlier messages yourself.
- The API key goes in a header and lives only on your server.

## Example
```python
r = requests.post(URL, timeout=30,
    headers={"Authorization": f"Bearer {KEY}"},
    json={"model": "some-model", "max_tokens": 300,
          "messages": [{"role": "user", "content": prompt}]})
r.raise_for_status()
```
- Placeholder URL and model; response field names differ per provider.

## Watch Out
- Always set a timeout and `max_tokens`, and log token usage from day one.
- Wrap the call in one function so retries, routing and mocks have a home.

## Key Takeaways
- An LLM call is a stateless HTTP request.
- Keep the key on the server and cap time and tokens.
- Wrap it once instead of scattering raw calls.

## Remember
One stateless call, wrapped once, with a timeout and a token cap.
