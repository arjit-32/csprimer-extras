# What Is MCP and What Problem Does It Solve?

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#121)
- **Why it matters:** MCP is becoming the common way to plug tools and data into AI apps without writing custom glue for every pairing.

## Overview
MCP (Model Context Protocol) is an open standard for connecting AI apps to tools and data, like USB-C for AI. Before it, every app needed a custom connector for every tool: N apps times M tools.

## Diagram
```text
 App 1 --+                 +-- Jira
 App 2 --+--> MCP (one) ---+-- Wiki
 App 3 --+                 +-- DB
 Without MCP: 3 x 3 = 9 connectors
 With MCP:    3 clients + 3 servers = 6 pieces
```
*Many-to-many wiring collapses into one shared protocol.*

## How It Works
- Introduced by Anthropic in late 2024 and now used across the ecosystem. Messages are JSON-RPC 2.0.
- A server exposes tools (actions), resources (data) and prompts (templates).
- A client inside an AI app connects, lists what is offered and lets the model use it.
- Transports: stdio for local processes, Streamable HTTP for remote.

## Example
A knowledge assistant needs Jira, Confluence and a company DB.
- Without MCP: three custom integrations inside your app.
- With MCP: three MCP servers, one protocol, reusable in any MCP-capable app.

## Watch Out
- Treat servers like third-party code: review and pin versions. Their tool descriptions can carry prompt injection.
- MCP standardizes the plug, not safety. You still validate and authorize. It is a protocol, not an agent.

## Key Takeaways
- MCP turns N times M integrations into N plus M.
- Servers expose tools, resources and prompts over one protocol.
- Security is still your job.

## Remember
MCP standardizes the plug, not the safety: you still validate and authorize.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IBM: What is Model Context Protocol (MCP)? (architecture overview)](https://www.ibm.com/think/topics/model-context-protocol) · credit: IBM
- [KDnuggets: A gentle introduction to MCP servers and clients (architecture figure)](https://www.kdnuggets.com/?p=196096) · credit: KDnuggets / Model Context Protocol project
