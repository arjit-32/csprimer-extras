# Combine RAG and MCP in One Assistant

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#195)
- **Why it matters:** Real assistants need both knowledge from documents and live actions or data from tools.

## Overview
RAG answers from indexed documents, which can be stale. MCP (Model Context Protocol) gives the model a standard way to call tools and read live systems such as tickets, calendars and databases. RAG alone cannot check live status; tools alone cannot search large knowledge. RAG is the library, MCP tools are the phone to live systems.

## Diagram
```text
 Question --> Router --+--> RAG: vector search --> passages --+
                       |                                      |
                       +--> MCP tool: ticket/incident API ----+
                            (live, permission-checked)        |
                                                              v
                                Context --> LLM --> answer + citations
```
*The router sends knowledge questions to retrieval and live-fact questions to tools.*

## How It Works
- **Route:** "What is our refund policy?" goes to retrieval; "What is the status of ticket 123?" goes to a tool.
- MCP servers expose tools and resources in a standard format any compatible client can discover and call.
- The model chooses tools (tool calling); your application executes them, enforcing permissions and limits.
- Retrieved passages plus tool outputs go into the context, and the answer cites both.
- Treat all retrieved text and tool output as untrusted input (prompt injection risk).

## Example
Question: "Is the Falcon outage covered by our SLA policy?"
- Step 1, tool via MCP: fetch live incident status and duration.
- Step 2, RAG: retrieve SLA policy passages.
- Step 3, model: compare incident facts with the policy.
- Step 4: answer with citations to the policy and the incident record.

## Watch Out
- Give each MCP server only the tools and scopes needed; review third-party servers before trusting them.
- Start with read-only tools; require approval for write actions (see #196).
- Cap tool calls per request to avoid loops and cost.
- Many overlapping tools hurt selection accuracy; log each call with parameters, caller identity and result status.

## Remember
Use retrieval for knowledge and tools for live facts, with the same permissions and caution on both.

## Script Overview
- **Hook:** "Your assistant needs both documents and live data."
  - Show: face-to-camera with a text overlay: documents plus live data
- **Point 1:** "RAG searches indexed knowledge, but it can be stale."
  - Show: the diagram, highlighting the RAG branch
- **Point 2:** "MCP tools read live systems through a standard interface."
  - Show: the diagram, highlighting the MCP tool branch
- **Point 3:** "Route each question, enforce permissions, and treat all text as untrusted."
  - Show: text overlay: route, permit, distrust
- **Example:** "An SLA question combines live incident data with retrieved policy passages."
  - Show: the four-step Example list on screen
- **Takeaway:** "Retrieval for knowledge, tools for live facts."
  - Show: face-to-camera with the Remember line as text overlay
