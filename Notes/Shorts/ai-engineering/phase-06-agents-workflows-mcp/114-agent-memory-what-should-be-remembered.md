# Agent Memory: What Should Be Remembered?

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#114)
- **Why it matters:** The model is stateless; what you choose to store and re-send decides quality, cost and privacy.

## Overview
An LLM remembers nothing between calls; everything it "knows" is in the prompt. Remember everything and the agent is slow, costly and distracted. Remember nothing and it repeats itself. Memory is curation.

## How It Works
- Keep: task state, key facts and IDs from tool results, user preferences, decisions and corrections.
- Drop: raw logs, big documents (store a reference), chit-chat, dead ends, secrets.
- Store compact summaries plus a pointer to the source.
- Add metadata: when, which user, source, expiry.

## Example
After a long session with a knowledge assistant:
- "User is on the London finance team": keep.
- 40-page policy from a tool: keep doc ID plus a one-line summary.
- Three failed searches: drop.
- A pasted password: never store.

## Watch Out
- Scope memory per user; a cross-user leak is a serious bug. Let users view and delete it.
- Memory can be stale or carry injected text, so treat recalled memory as untrusted.

## Key Takeaways
- Store distilled facts, not transcripts.
- Keep pointers to big sources instead of copies.
- Scope, expire and let users delete memory.

## Remember
Memory is curation: keep what makes tomorrow's job easier, and drop the rest.
