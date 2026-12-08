# How AI Applications Manage State

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#9)
- **Why it matters:** LLMs remember nothing between calls; your app must decide what to store, where and for how long.

## Overview
A model call is independent: the model doesn't remember your last message. For a chat to feel continuous, your app keeps the history and resends it every time.

## How It Works
- Each request includes the messages the model should see; the API stores nothing for you by default.
- The app keys history by session or user ID: load, append the user message, send, save the reply.
- In-process memory is lost on restart and breaks with multiple servers, so use a shared store such as a database or Redis.
- History grows and costs tokens on every turn, so eventually trim or summarize it.

## Example
```python
history = {}   # session_id -> messages (use a DB in real life)

def chat(session_id, text, llm):
    msgs = history.setdefault(session_id, [])
    msgs.append({"role": "user", "content": text})
    reply = llm(msgs)                   # model sees full history
    msgs.append({"role": "assistant", "content": reply})
    return reply
```
- With `llm = lambda m: f"saw {len(m)}"`, session `s1` sees 1 message, then 3; session `s2` sees 1.

## Watch Out
- A global dict in a multi-worker deployment gives each worker different history; keep servers stateless.
- Always key state by user and session, or one user's history leaks into another's.

## Key Takeaways
- The model is stateless; the app owns the memory.
- Store history in a shared, keyed store, not process memory.
- Longer history costs more tokens, so trim it.

## Remember
The model forgets everything, so your app owns the memory.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [KodeKloud: LangChain memory (diagram of user, memory, model and Redis/SQLite stores)](https://notes.kodekloud.com/docs/LangChain/Key-Components-of-LangChain/Memory/page) · credit: KodeKloud
