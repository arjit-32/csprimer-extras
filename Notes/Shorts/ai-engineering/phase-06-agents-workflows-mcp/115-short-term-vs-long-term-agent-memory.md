# Short-Term vs Long-Term Agent Memory

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#115)
- **Why it matters:** Two different storage layers solve two different problems; mixing them up causes context bloat or forgetful agents.

## Overview
Context windows are finite, yet users expect continuity. Short-term memory is the context for the current task; long-term memory is external storage that outlives it.

## Diagram
```text
 SHORT-TERM (context)            LONG-TERM (external)
 summary + last ~6 turns   <---  SQL / key-value: exact facts
                           read: vector store: fuzzy notes
          --> write: distill after the run, save with metadata
```
*Work from the desk, fetch from the filing cabinet.*

## How It Works
- Short-term: message history in the context. When long, trim old turns or replace them with a running summary.
- Long-term: a database for exact facts (preferences), a vector store for fuzzy recall of past notes.
- Write: after a run, distill what matters and save it.
- Read: retrieve a few relevant items by user and similarity and inject them.

## Example
```python
messages = [summary_msg] + messages[-6:]                   # short-term
facts = memory_store.search(user_id, user_msg, top_k=3)    # long-term
```
`memory_store` is a placeholder. The model sees a short window plus 3 relevant facts, not the whole history.

## Watch Out
- Summaries lose detail; keep key facts in structured storage too.
- Retrieval adds latency and tokens, so fetch a few items. Check what the model writes to memory.

## Key Takeaways
- Short-term is the context window; long-term is external storage.
- Summarize to shrink, retrieve to recall.
- One ever-growing message list is not memory.

## Remember
Work from the desk, and fetch from the filing cabinet only what is relevant.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [DEV Community: AI agent memory, short-term and long-term design (flow diagram)](https://dev.to/merbayerp/ai-agent-memory-short-term-and-long-term-memory-design-2onl) · credit: DEV Community author
