# How to Store Conversation History

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#71)
- **Why it matters:** Because the API is stateless, your app must persist and reload conversations reliably and safely.

## Overview
Users return later and switch devices, but the model keeps no memory. Without storage you cannot resume, audit, debug or compute per-conversation cost.

## Diagram
```text
user msg --> save it --> load history --> trim to budget
                                               |
                                               v
reply to user <-- save answer + tokens <-- call model
```
*One turn: the database, not the model, holds the conversation.*

## How It Works
- Tables: conversations (id, user id, created at) and messages (id, conversation id, role, content, token counts, model, prompt version, timestamp).
- Per turn: load messages, apply budget and trimming (#67, #69), call the model, save the user message and the answer.
- Store tool calls and results as messages too if they will be replayed.
- Store the full history even if you send a trimmed version.
- Scope every query by user id so one user cannot read another's chat.

## Example
```sql
CREATE TABLE messages (
  id BIGSERIAL PRIMARY KEY,
  conversation_id UUID NOT NULL,
  role TEXT NOT NULL,          -- system | user | assistant | tool
  content TEXT NOT NULL,
  tokens_in INT, tokens_out INT,
  created_at TIMESTAMPTZ DEFAULT now()
);
CREATE INDEX ON messages (conversation_id, id);
```

The index makes loading one conversation in order fast, and token columns support cost reports. Ownership lives on the conversations table, which you join and check.

## Watch Out
- Encrypt at rest and treat transcripts as sensitive; define retention and deletion, and consider redacting personal data.
- Save the user message before the model call so a crash does not lose it.
- For cancelled streams, decide whether to save the partial reply.
- Do not rely on the browser to send the history; users can forge it.

## Remember
The model forgets, so your database must remember, safely.

## Script Overview
- **Hook:** "The model remembers nothing, so where does your chat history actually live?"
  - Show: Face-to-camera, then the diagram with the database steps highlighted.
- **Point 1:** "Store conversations and messages with role, tokens, model and prompt version."
  - Show: Code block: the CREATE TABLE statement.
- **Point 2:** "Each turn: load, trim to budget, call, then save both sides."
  - Show: Diagram: the turn loop.
- **Point 3:** "Scope every query by user, encrypt, and set retention and deletion rules."
  - Show: Text overlay: 'Scope + encrypt + retention'.
- **Example:** "A messages table with an index on conversation id and message id."
  - Show: Code block from Example, highlighting the CREATE INDEX line.
- **Takeaway:** "The model forgets, so your database must remember, safely."
  - Show: Face-to-camera with the Remember line as a text overlay.
