# How MCP Tool Discovery and Invocation Work

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#125)
- **Why it matters:** Seeing the actual messages demystifies MCP and makes debugging connection and tool problems much easier.

## Overview
A client cannot know ahead of time what a server offers, so it asks at runtime. A fixed JSON-RPC flow (initialize, list, call) lets any client work with any server.

## Diagram
```text
Client                          Server
  |-- initialize ---------------->|
  |<-- result (version, caps) ----|
  |-- notifications/initialized ->|
  |-- tools/list ---------------->|
  |<-- [name, description, schema]|
  |-- tools/call (name, args) --->|
  |<-- content + isError ---------|
```
*Handshake, discovery, invocation. Shown for the stateful 2025 spec revisions; newer revisions may differ.*

## How It Works
- Messages are JSON-RPC 2.0: requests with an `id`, responses and one-way notifications.
- Initialize negotiates version and capabilities.
- `tools/list` returns each tool's name, description and input schema; the host turns them into the model's tool definitions.
- When the model picks a tool, the host sends `tools/call`. The result carries content plus an error flag.

## Example
```json
{"jsonrpc":"2.0","id":7,"method":"tools/call",
 "params":{"name":"get_leave_balance","arguments":{"employee_id":"E42"}}}
{"jsonrpc":"2.0","id":7,
 "result":{"content":[{"type":"text","text":"E42 has 12 days left."}],"isError":false}}
```
The `id` ties response to request. Fields are trimmed.

## Watch Out
- A failed tool (`isError`) is different from a protocol error (JSON-RPC error).
- Treat tool descriptions and results from servers as untrusted text.

## Key Takeaways
- Discovery first: `tools/list`.
- Invocation second: `tools/call`.
- Log request and response pairs by `id` when debugging.

## Remember
Ask the server what it has with tools/list, then use it with tools/call.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MCP specification: Lifecycle (initialize handshake)](https://modelcontextprotocol.io/specification/2025-11-25/basic/lifecycle) · credit: Model Context Protocol project
