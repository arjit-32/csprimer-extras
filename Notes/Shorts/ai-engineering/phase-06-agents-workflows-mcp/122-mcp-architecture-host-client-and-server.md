# MCP Architecture: Host, Client and Server

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#122)
- **Why it matters:** Knowing who is who tells you where connections, permissions and trust boundaries sit.

## Overview
MCP has three roles: host, client and server. The host is the AI app, a client is one connection inside it, and a server provides capabilities. Knowing who is who shows where connections, permissions and trust boundaries sit.

## Diagram
```text
+--------------------- HOST (AI app) ---------------------+
|  Model + user consent + policy (trust boundary)         |
|     |                         |                         |
|  +--v------+              +---v-----+                   |
|  |Client 1 |              |Client 2 |                   |
|  +--+------+              +---+-----+                   |
+-----|-------------------------|-------------------------+
      | stdio                   | Streamable HTTP
+-----v---------+         +-----v---------+
| Server: files |         | Server: wiki  |
+---------------+         +---------------+
```
*One host, one client per server; servers never see each other.*

## How It Works
- **Host:** the AI app the user uses (chat app, IDE, your agent). It runs the model, manages user consent and decides what the model sees.
- **Client:** a component inside the host holding one connection to one server. One host usually has several clients, one per server.
- **Server:** a program exposing tools, resources and prompts for some system.
- On connect, an initialization handshake negotiates protocol version and capabilities.
- Transport is stdio (host launches a local subprocess) or Streamable HTTP (remote). Servers can also ask the client for things like model sampling or user input, if supported.

## Example
Your knowledge assistant (host) starts two clients:

- **Client 1**: Server: Local filesystem server; Transport: stdio
- **Client 2**: Server: Company wiki server; Transport: Streamable HTTP

The model sees tools from both, but each server talks only through its own client and cannot see the other.

## Watch Out
- The host is the trust boundary: it decides which servers to connect and which calls to allow.
- Keep servers isolated; one should not read another's data.
- Local stdio servers run with your user's permissions, so be careful what you launch. Remote servers need proper authentication (#126).
- Commonly confused: host and client. The client is a part inside the host.

## Remember
The host is the trust boundary: one client per server, and the host decides what is allowed.

## Script Overview
- **Hook:** "MCP has three roles, and mixing them up misplaces your security."
  - Show: Face-to-camera, then three text labels: host, client, server.
- **Point 1:** "The host is the AI app: it owns the model, the user and the rules."
  - Show: The Diagram, highlighting the outer HOST box.
- **Point 2:** "Inside it, each client holds one connection to exactly one server."
  - Show: The Diagram, tracing the two arrows down from the clients.
- **Point 3:** "Servers expose tools, resources and prompts, and stay isolated from each other."
  - Show: The two server boxes with a crossed-out line between them.
- **Example:** "A filesystem client over stdio and a wiki client over HTTP, neither sees the other."
  - Show: The Example list next to the Diagram.
- **Takeaway:** "The host is the trust boundary: it decides which servers and calls are allowed."
  - Show: Face-to-camera with the Remember line as a text overlay.
