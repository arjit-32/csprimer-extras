# Combine RAG and MCP in One Assistant

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#195)
- **Why it matters:** Real assistants need both knowledge from documents and live data or actions from tools.

## Overview
RAG answers from indexed documents, which can be stale. MCP (Model Context Protocol) is a standard way to expose tools and live systems like tickets and databases to a model. RAG is the library, MCP tools are the phone to live systems.

## Diagram
```text
 Question --> router --+--> RAG: vector search --> passages --+
                       +--> MCP tool: ticket API (live) ------+
                                                              v
                                    context --> LLM --> answer + citations
```
*Knowledge questions go to retrieval, live-fact questions go to tools.*

## How It Works
- "What is our refund policy?" goes to retrieval. "Status of ticket 123?" goes to a tool.
- The model chooses tools, and your application executes them, enforcing permissions and limits.
- Passages and tool outputs go into the context and the answer cites both.
- Treat all retrieved text and tool output as untrusted (prompt injection).

## Example
```text
Q: "Is the Falcon outage covered by our SLA?"
1. MCP tool: fetch live incident status and duration
2. RAG: retrieve the SLA policy passages
3. Model: compare facts to policy, cite both
```

## Watch Out
- Give each MCP server only the scopes it needs. Start read-only, and require human approval for writes.
- Cap tool calls per request, and log each call with caller identity.

## Key Takeaways
- Retrieval for knowledge, tools for live facts.
- Same permissions and caution on both.
- Cap and log every tool call.

## Remember
Documents for what we know, tools for what is true right now.
