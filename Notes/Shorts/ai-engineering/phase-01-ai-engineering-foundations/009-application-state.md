# How AI Applications Manage State

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#9)
- **Why it matters:** LLMs remember nothing between calls; your app must decide what to store, where and for how long.

## Overview
A model call is independent: the model doesn't remember your last message. For a chat to feel continuous, your app must keep history and resend it each time. Without deliberate state design you get lost context, mixed-up users or servers that can't scale.

## How It Works
- Each request includes the messages the model should see; nothing is remembered provider-side by default.
- The app stores history per session or user ID: load, append the new message, send, save the reply.
- In-process memory is lost on restart and breaks with multiple servers; use a shared store such as a database or Redis.
- History grows and costs tokens, so eventually trim or summarize it.
- Keep conversation, user profile and request-scoped data apart.

## Example
```python
history = {}   # session_id -> list of messages (use a DB in real life)

def chat(session_id, text, llm):
    msgs = history.setdefault(session_id, [])
    msgs.append({"role": "user", "content": text})
    reply = llm(msgs)                      # model sees full history
    msgs.append({"role": "assistant", "content": reply})
    return reply

llm = lambda m: f"I have seen {len(m)} message(s)"
print(chat("s1", "hi", llm)); print(chat("s1", "again", llm)); print(chat("s2", "hi", llm))
```
Output: 1, 3, 1 messages seen. Sessions are isolated by ID.

## Watch Out
- Keep web servers stateless; put state in a shared store so any instance can serve any request.
- Always key state by user and session to avoid leaking one user's history to another.
- Common mistake: a global dict in a multi-worker deployment, so each worker has different history.
- Common mistake: sensitive data in history with no retention policy; longer history also costs more tokens every turn.

## Remember
The model forgets everything, so your app owns the memory.

## Script Overview
- **Hook:** "Your chatbot remembers nothing. Every call starts from zero."
  - Show: Face-to-camera, then a chat where the bot forgets a name.
- **Point 1:** "Your app stores history and resends it with every request."
  - Show: Text overlay: load history, send to LLM, save reply.
- **Point 2:** "Use a shared store keyed by session, not a global dict."
  - Show: Text overlay: shared store keyed by session ID.
- **Point 3:** "History grows token cost, so trim or summarize."
  - Show: Text overlay: message count rising, cost rising.
- **Example:** "Two sessions stay isolated by ID."
  - Show: Terminal running the Example code, outputs 1, 3, 1.
- **Takeaway:** "The model forgets everything; your app owns the memory."
  - Show: Face-to-camera, Remember line as a text overlay.
