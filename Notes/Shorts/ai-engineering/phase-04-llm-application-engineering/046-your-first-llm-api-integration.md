# Your First LLM API Integration

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#46)
- **Why it matters:** Every AI feature starts with one HTTP call to a model; getting it right sets the base for everything else.

## Overview
Models run on someone else's GPUs, and an LLM API turns "generate text" into a normal network call. It is a stateless remote function: you send messages and settings, and get back generated text plus usage numbers.

## Diagram
```text
+----------+  POST: model, messages, max_tokens   +-------------+
| your     | -----------------------------------> | LLM API     |
| backend  |  header: API key (server side only)  | (stateless) |
|          | <----------------------------------- |             |
+----------+  text, finish reason, token usage    +-------------+

 next turn? resend the earlier messages yourself.
```
*An LLM call is one stateless HTTP request and response.*

## How It Works
- **Request:** model name, a list of messages (role + content), and parameters such as `temperature` and a max output tokens limit.
- The API key goes in a header and must stay on the server, never in browser code.
- **Response:** generated text, a finish reason (finished naturally vs hit the token limit), and input and output token counts.
- The call is stateless: to continue a chat you resend the earlier messages.
- Exact field names differ per provider (see #48), so check the SDK docs.

## Example
```python
import os, requests

def ask(prompt: str) -> str:
    r = requests.post(
        os.environ["LLM_URL"],
        headers={"Authorization": f"Bearer {os.environ['LLM_KEY']}"},
        json={"model": "some-model", "max_tokens": 300,
              "messages": [{"role": "user", "content": prompt}]},
        timeout=30,
    )
    r.raise_for_status()
    return r.json()["text"]  # field name varies by provider
```
A minimal wrapper with a placeholder URL and fields (no real call); it returns a string such as "Our leave policy allows ...". The key comes from the environment, `timeout` and `raise_for_status` stop failures going unnoticed, and `max_tokens` caps cost and length.

## Watch Out
- Keep keys server-side and call the model from your backend.
- Always set a timeout and a max output length.
- Log token usage per request from day one; cost problems are invisible otherwise.
- Common mistake: sprinkling raw provider calls across the codebase instead of wrapping the call in one function, which is where retries, routing and mocks go later.

## Remember
An LLM call is just a stateless HTTP request, so wrap it once, secure the key and cap time and tokens.

## Script Overview
- **Hook:** "Every AI feature starts with one HTTP call."
  - Show: face-to-camera, then the Diagram.
- **Point 1:** "Send model, messages and parameters; get text, finish reason and token usage."
  - Show: the Diagram's request and response arrows.
- **Point 2:** "It is stateless, so you resend the history to continue a chat."
  - Show: text overlay under the Diagram: resend the earlier messages.
- **Point 3:** "Keep the key on the server, and set a timeout and a max token limit."
  - Show: the code block's headers, timeout and max_tokens lines highlighted.
- **Example:** "A small ask() function reads the key from the environment and caps time and tokens."
  - Show: the code block on screen.
- **Takeaway:** "Wrap the call once, secure the key, and cap time and tokens."
  - Show: face-to-camera with the Remember line overlaid.
