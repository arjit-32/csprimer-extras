# How MCP Tool Discovery and Invocation Work

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#125)
- **Why it matters:** Seeing the actual messages demystifies MCP and makes debugging connection and tool problems much easier.

## Overview
A client cannot know ahead of time what a server offers, so it asks at runtime. A fixed JSON-RPC message flow (initialize, list, call) lets any client work with any server.

## Diagram
```text
Client                               Server
  |--- initialize (version, caps) ---->|
  |<-- result (version, caps) ---------|
  |--- notifications/initialized ----->|
  |                                    |
  |--- tools/list --------------------->|
  |<-- [name, description, schema] ----|
  |                                    |
  |--- tools/call (name, args) -------->|
  |<-- content + isError --------------|
```
*Handshake, then discovery, then invocation.*

## How It Works
- Messages are JSON-RPC 2.0: requests with an `id`, responses, and one-way notifications.
- **Initialize:** client sends its protocol version and capabilities, server replies with its own, then client sends an `initialized` notification.
- **Discovery:** `tools/list` returns each tool's name, description and input schema (supports pagination). The host turns these into the model's tool definitions.
- **Invocation:** when the model picks a tool, the host (after any approval) sends `tools/call` with name and arguments. The server returns content plus an error flag if the tool failed.
- Protocol problems (unknown tool, bad request) come back as JSON-RPC errors. If the tool set changes, a supporting server sends a list-changed notification so the client re-lists.

## Example
A simplified `tools/call` exchange (fields trimmed):

```json
{"jsonrpc": "2.0", "id": 7, "method": "tools/call",
 "params": {"name": "get_leave_balance", "arguments": {"employee_id": "E42"}}}
{"jsonrpc": "2.0", "id": 7,
 "result": {"content": [{"type": "text", "text": "E42 has 12 days left."}], "isError": false}}
```

The `id` ties response to request. The model never sees JSON-RPC; the host turns the result into a tool message.

## Watch Out
- Cache the tool list but refresh on list-changed notifications.
- Apply timeouts and cancellation for slow calls, and log request/response pairs by `id`.
- Treat tool descriptions and results from servers as untrusted text.
- Commonly confused: a failed tool (result with error flag) versus a protocol error.

## Remember
Discovery then invocation: ask the server what it has with tools/list, then use it with tools/call.

## Script Overview
- **Hook:** "How does an AI app learn what an MCP server can do?"
  - Show: Face-to-camera, then the Diagram's first lines appearing one by one.
- **Point 1:** "It asks at runtime: an initialize handshake, then tools/list."
  - Show: The Diagram, highlighting initialize and tools/list.
- **Point 2:** "tools/list returns names, descriptions and schemas that become the model's tools."
  - Show: The Diagram's list reply, with a text overlay 'name, description, schema'.
- **Point 3:** "When the model picks a tool, the host sends tools/call with arguments."
  - Show: The Diagram, highlighting the tools/call exchange.
- **Example:** "One call to get_leave_balance returns 'E42 has 12 days left.'"
  - Show: The JSON code block, highlighting the matching id of 7.
- **Takeaway:** "Ask what exists, then call it, and treat results as untrusted."
  - Show: Face-to-camera with the Remember line as a text overlay.
