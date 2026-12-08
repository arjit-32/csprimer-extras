# Short-Term vs Long-Term Agent Memory

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#115)
- **Why it matters:** Two different storage layers solve two different problems; mixing them up causes context bloat or forgetful agents.

## Overview
Context windows are finite, yet users expect continuity across long tasks and sessions. Two storage layers solve two problems: cheap working memory for the current task and durable storage for what outlives it. Mixing them causes context bloat or forgetful agents.

## Diagram
```text
   SHORT-TERM (context window)        LONG-TERM (external)
 +-----------------------------+    +------------------------+
 | summary + last ~6 turns     |    | key-value / SQL: facts |
 | (trim or summarize old)     |    | vector store: notes    |
 +--------------+--------------+    +-----------+------------+
                ^                               |
                |    read: retrieve top 3       |
                +-------------------------------+
                |
                +----> write: distill after run, save with metadata
```
*Work from the desk (context) and fetch from the filing cabinet (storage).*

## How It Works
- Short-term: the message history in the context window, within a session or run.
- When it grows too long, trim old turns or replace them with a running summary.
- Long-term: external storage, a relational or key-value store for exact facts (preferences, profile) and a vector store for fuzzy recall of past notes.
- Write: after a run, distill what is worth keeping and save it with metadata.
- Read: at the start (or when needed), retrieve relevant items by user, recency and similarity, and inject a few into the prompt.

## Example
```python
# short-term: keep recent turns, summarize the rest
messages = [summary_msg] + messages[-6:]
# long-term: recall before answering
facts = memory_store.search(user_id, query=user_msg, top_k=3)
prompt_context = "\n".join(f["text"] for f in facts)
```
`memory_store` is a placeholder. The model sees a short recent window plus 3 relevant remembered facts, not the whole history.

## Watch Out
- Retrieval adds latency and tokens; fetch a few items, not dozens.
- Summaries lose detail and can drift; keep important facts in structured storage too.
- Letting the model write memory freely can store errors or injected text; check what gets saved.
- Enforce per-user isolation and deletion.
- Common mistake: relying on one ever-growing message list as memory.

## Remember
Work from the desk, and fetch from the filing cabinet only what is relevant.

## Script Overview
- **Hook:** "Your agent forgets everything between sessions. Or it drowns in its own history. Which is it?"
  - Show: Face to camera, then the Diagram's two boxes.
- **Point 1:** "Short-term memory is the message history in the context window."
  - Show: The Diagram's left box.
- **Point 2:** "Long-term memory is external: structured facts and a vector store for fuzzy recall."
  - Show: The Diagram's right box.
- **Point 3:** "Write by distilling after a run, and read by retrieving a few relevant items."
  - Show: The Diagram's read and write arrows.
- **Example:** "The model sees a short recent window plus three remembered facts, not the whole history."
  - Show: The Python code block, highlighting messages[-6:] and top_k=3.
- **Takeaway:** "Work from the desk, and fetch from the filing cabinet only what is relevant."
  - Show: Face to camera with the line as a text overlay.
