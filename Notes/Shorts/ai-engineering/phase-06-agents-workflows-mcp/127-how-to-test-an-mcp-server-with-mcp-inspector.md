# How to Test an MCP Server with MCP Inspector

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#127)
- **Why it matters:** Testing a server directly, without a model in the loop, separates your bugs from the model's mistakes.

## Overview
MCP Inspector is the official developer tool for testing and debugging MCP servers, like Postman for MCP. When a tool fails inside a chat app you cannot tell whether the server, schema, client or model is at fault. Inspector calls your server directly and shows the raw messages.

## How It Works
- It runs via `npx` and opens a local web UI.
- It acts as an MCP client: choose a transport (stdio or HTTP), connect, and it performs the initialize handshake.
- Tabs let you browse tools, resources and prompts, fill in arguments, run them and view results.
- A message/history pane shows the raw JSON-RPC traffic.
- Typical loop: change server code, reconnect, run the tool with good and bad inputs, inspect output and errors.

## Example
For a Python stdio server in `server.py`:

```bash
npx @modelcontextprotocol/inspector python server.py
```

Expected: it prints a local URL (some versions include a session token). Open it, click Connect, open Tools, run `get_leave_balance` with `{"employee_id": "E42"}` and check the result and raw messages. Flags and UI vary by version, so check the README.

## Watch Out
- Use Inspector for manual checks, then add automated tests: unit tests on tool functions plus integration tests with an MCP client library.
- Test bad inputs, missing permissions, timeouts and large outputs, not just the happy path, and check that tool descriptions read well.
- Do not casually run Inspector against production servers with real credentials, and keep it bound to localhost.
- Common mistake: debugging through a full chat app and blaming the model.

## Remember
Test your MCP server directly with Inspector before blaming the model or the chat app.

## Script Overview
- **Hook:** "Your MCP tool fails in the chat app. Is it the server or the model?"
  - Show: Face-to-camera, then a chat window showing a failed tool call.
- **Point 1:** "MCP Inspector is a local UI that acts as a client to your server."
  - Show: Terminal running the npx inspector command, then the browser UI.
- **Point 2:** "Browse tools, run them by hand, and watch the raw JSON-RPC messages."
  - Show: Screen recording of Connect, Tools, and the message history pane.
- **Point 3:** "Then add automated tests for bad inputs, permissions and timeouts."
  - Show: Text overlay listing: bad input, no permission, timeout, huge output.
- **Example:** "Run inspector against server.py and call get_leave_balance with E42."
  - Show: The bash code block, then the Inspector result panel.
- **Takeaway:** "Test the server directly before blaming the model."
  - Show: Face-to-camera with the Remember line as a text overlay.
