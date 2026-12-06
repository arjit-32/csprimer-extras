# What Is MCP and What Problem Does It Solve?

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#121)
- **Why it matters:** MCP is becoming the common way to plug tools and data into AI apps without writing custom glue for every pairing.

## Overview
MCP (Model Context Protocol) is an open standard for plugging tools and data into AI apps, like USB-C for AI tools. Before it, every app needed a custom connector for every tool: N apps times M tools, each with its own format, auth and upkeep.

## Diagram
```text
+-------+     +--------------+     +--------+
| App 1 |--+  |              |  +--| Jira   |
+-------+  |  |  MCP         |  |  +--------+
| App 2 |--+->|  (one common |--+--| Wiki   |
+-------+  |  |   protocol)  |  |  +--------+
| App 3 |--+  |              |  +--| DB     |
+-------+     +--------------+     +--------+
Without MCP: 3 apps x 3 tools = 9 custom connectors
With MCP:    3 clients + 3 servers = 6 pieces
```
*Many-to-many wiring collapses into one shared protocol.*

## How It Works
- MCP is an open protocol introduced by Anthropic, now used across the ecosystem. Messages use JSON-RPC 2.0.
- A **server** exposes tools (actions), resources (data) and prompts (templates).
- A **client** inside an AI app connects to a server, lists what it offers and lets the model use it.
- Two standard transports: stdio (local process) and Streamable HTTP (remote).
- It standardizes how tools are described and called. It does not make the model smarter, and the app must still enforce safety.

## Example
- A knowledge assistant needs Jira, Confluence and a company DB.
- Without MCP: three custom integrations inside your app, and a new set if you switch apps.
- With MCP: three MCP servers (existing or your own), one protocol, and the same servers work in other MCP-capable apps.

## Watch Out
- Treat MCP servers like third-party code: review, restrict and pin versions. Tool descriptions come from servers, so a malicious one can try prompt injection through them.
- MCP does not replace your own authorization and validation.
- Many tools in one app still hurt tool selection; expose only what is needed.
- Commonly confused: MCP is a protocol, not a framework or an agent.

## Remember
MCP standardizes the plug, not the safety: you still validate and authorize.

## Script Overview
- **Hook:** "Why does every AI app rebuild the same Jira integration?"
  - Show: Face-to-camera, then a text overlay: '3 apps x 3 tools = 9 connectors'.
- **Point 1:** "Without a standard, apps times tools means a custom connector for every pair."
  - Show: The Diagram, highlighting the nine connector lines.
- **Point 2:** "MCP is one open protocol: servers expose tools and data, any app connects."
  - Show: The Diagram's middle box, pointing at the shared protocol.
- **Point 3:** "Think USB-C: build the server once, use it in every MCP app."
  - Show: Text overlay 'USB-C for AI tools' next to a plug sketch.
- **Example:** "Jira, Confluence and a company database become three servers on one protocol."
  - Show: The Example bullets: before and after lists side by side.
- **Takeaway:** "MCP standardizes the plug, not the safety: you still validate and authorize."
  - Show: Face-to-camera with the Remember line as a text overlay.
