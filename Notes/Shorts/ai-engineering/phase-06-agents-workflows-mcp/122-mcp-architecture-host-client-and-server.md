# MCP Architecture: Host, Client and Server

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#122)
- **Why it matters:** Knowing who is who tells you where connections, permissions and trust boundaries sit.

## Overview
MCP has three roles. The host is the AI app, a client is one connection inside it, and a server provides capabilities. The host is where trust decisions are made.

## Diagram
```text
+---------------- HOST (AI app) ----------------+
|  model + user consent + policy                 |
|   Client 1                 Client 2            |
+-----|--------------------------|---------------+
      | stdio                    | Streamable HTTP
 Server: files              Server: wiki
```
*One host, one client per server; servers never see each other.*

## How It Works
- Host: the app the user runs (chat app, IDE, your agent). It runs the model, handles consent and decides what the model sees.
- Client: lives in the host, holds one connection to one server.
- Server: exposes tools, resources and prompts for some system.
- Connection starts with a handshake that negotiates version and capabilities.

## Example
Your knowledge assistant (host) starts two clients:
- Client 1: local filesystem server over stdio.
- Client 2: company wiki server over Streamable HTTP.
- The model sees tools from both, but each server only talks through its own client.

## Watch Out
- The host is the trust boundary: it picks which servers to connect and which calls to allow.
- Local stdio servers run with your user's permissions. Do not confuse host with client.

## Key Takeaways
- Host contains clients; each client talks to one server.
- The host enforces consent and policy.
- Servers are isolated from each other.

## Remember
The host is the trust boundary: one client per server, and the host decides what is allowed.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MCP specification: Architecture (host, client, server)](https://modelcontextprotocol.io/specification/latest/architecture) · credit: Model Context Protocol project
