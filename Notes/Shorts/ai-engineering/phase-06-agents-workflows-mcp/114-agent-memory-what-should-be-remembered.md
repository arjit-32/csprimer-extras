# Agent Memory: What Should Be Remembered?

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#114)
- **Why it matters:** The model is stateless; what you choose to store and re-send decides quality, cost and privacy.

## Overview
An LLM remembers nothing between calls; everything it "knows" is in the prompt you send. Remembering everything makes an agent slow, expensive and distracted, while remembering nothing makes it repeat itself. Memory is a curation problem.

## How It Works
- Worth storing: task state (goal, steps done), key tool-result facts and IDs, user preferences and stable facts, decisions and corrections, optionally procedures that worked.
- Usually not worth storing: raw logs, large documents (store a reference), chit-chat, failed dead-ends, secrets, anything the user has not agreed to keep.
- Store compact summaries plus pointers to the source.
- Add metadata: when, source, which user, and when it expires.

## Example
After a long session with a knowledge assistant:
- "User is in the London finance team": keep (stable fact).
- "Wants answers citing document IDs": keep (preference).
- Full 40-page policy returned by a tool: keep doc ID plus a one-line summary.
- Three failed search attempts: drop.
- User's pasted password: never store.

## Watch Out
- Scope memory per user and tenant; a leak across users is a serious bug.
- Let users see and delete what is remembered; consider privacy and retention rules.
- Memory can be wrong or stale; keep timestamps and allow correction.
- Stored text can carry prompt injection, so treat recalled memory as untrusted input.
- Common mistake: dumping the whole conversation into memory instead of distilling it.

## Remember
Memory is curation: keep what makes tomorrow's job easier, and drop the rest.

## Script Overview
- **Hook:** "Should your agent remember everything? That might be the worst design choice."
  - Show: Face to camera, then a text overlay: remember everything vs nothing.
- **Point 1:** "The model is stateless, so memory is whatever you put back in the prompt."
  - Show: Text overlay: the prompt is the memory.
- **Point 2:** "Store task state, key facts, preferences and corrections as compact summaries with pointers."
  - Show: Keep and drop lists from the Example section.
- **Point 3:** "Drop raw logs, dead ends and chit-chat, and never store secrets."
  - Show: The drop list, with the password line highlighted.
- **Example:** "London finance team and cite document IDs are kept; a pasted password is never stored."
  - Show: The keep and drop examples on screen.
- **Takeaway:** "Memory is curation: keep what makes tomorrow's job easier, and drop the rest."
  - Show: Face to camera with the line as a text overlay.
