# How to Test an MCP Server with MCP Inspector

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#127)
- **Why it matters:** Testing a server directly, without a model in the loop, separates your bugs from the model's mistakes.

## Overview
MCP Inspector is the official developer tool for testing MCP servers, like Postman for MCP. When a tool fails inside a chat app you cannot tell if the server, schema, client or model is at fault. Inspector calls your server directly.

## How It Works
- It runs through `npx` and opens a local web UI.
- It acts as an MCP client: pick stdio or HTTP, connect, and it does the handshake.
- Tools, Resources and Prompts tabs let you fill in arguments, run and see results.
- A history pane shows the raw JSON-RPC messages.

## Example
```bash
npx @modelcontextprotocol/inspector python server.py
```
- Open the printed local URL, click Connect, open Tools.
- Run `get_leave_balance` with `{"employee_id": "E42"}`, then try bad inputs.
- Flags and UI vary by version; check the docs.

## Watch Out
- Inspector is for manual checks; add unit tests on tool functions and integration tests with an MCP client library.
- Keep it on localhost and avoid pointing it at production with real credentials.

## Key Takeaways
- Test the server directly before blaming the model.
- Inspector shows tools, results and raw messages.
- Follow up with automated tests.

## Remember
Test your MCP server directly with Inspector before blaming the model or the chat app.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MCP docs: Inspector (web client and tabs)](https://modelcontextprotocol.io/docs/tools/inspector) · credit: Model Context Protocol project
