# How to Store Conversation History

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#71)
- **Why it matters:** Because the API is stateless, your app must persist and reload conversations reliably and safely.

## Overview
Users return later and switch devices, but the model keeps no memory. Your database must hold the conversation, so you can resume, audit and compute cost per conversation.

## Diagram
```text
user msg -> save -> load history -> trim to budget -> call model
reply <- save answer + tokens <-------------------------+
```
*One turn: the database, not the model, holds the conversation.*

## How It Works
- Two tables: conversations (id, user id, created at) and messages (conversation id, role, content, token counts, model, prompt version).
- Per turn: load, trim to budget, call the model, save both messages.
- Store tool calls and results too if they will be replayed.
- Store the full history even if you send a trimmed one, and scope every query by user.

## Example
```sql
CREATE TABLE messages (
  id BIGSERIAL PRIMARY KEY, conversation_id UUID NOT NULL,
  role TEXT NOT NULL, content TEXT NOT NULL,
  tokens_in INT, tokens_out INT, created_at TIMESTAMPTZ DEFAULT now());
CREATE INDEX ON messages (conversation_id, id);
```

## Watch Out
- Save the user message before the model call so a crash does not lose it.
- Never trust the browser to send history. Treat transcripts as sensitive, with retention rules.

## Key Takeaways
- The model forgets, your database remembers.
- Save full history, send trimmed history.
- Scope by user and protect the data.

## Remember
The model forgets, so your database must remember, safely.
