# Authentication and Authorization in MCP

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#126)
- **Why it matters:** An MCP server is a door into real systems; weak auth turns an AI integration into a data breach.

## Overview
Remote MCP servers can reach private data and take actions, so they must know who is calling and what that caller may do. Authentication is who you are; authorization is what you may do.

## Diagram
```text
Client                MCP server             Auth server
  |-- get token (OAuth) --------------------->|
  |<-- access token (scope: docs:read) -------|
  |-- request + Bearer token -->|
  |      validate signature, expiry, audience
  |      check scope for THIS tool
  |<-- result or 403 -----------|
```
*Authenticate with a token, then authorize each tool call by scope.*

## How It Works
- stdio servers: the spec defines no auth; credentials come from environment or config, and the process runs with your permissions.
- HTTP servers: the spec uses an OAuth-based flow with bearer tokens. It has changed across versions, so check the current one.
- The server validates every token: signature, expiry and audience.
- Map scopes to tools and data, checked inside the server. Never pass the client's token through downstream; use the server's own credentials or a properly exchanged token.

## Example
`ctx` is a placeholder for validated token claims.
```python
def delete_document(doc_id: str, ctx) -> str:
    if "docs:delete" not in ctx.scopes:
        raise PermissionError("Missing scope docs:delete")
```
A token with only `docs:read` is refused here.

## Watch Out
- Use short-lived tokens, least-privilege scopes and HTTPS. Keep secrets out of descriptions and outputs.
- One shared admin key behind the server breaks per-user access rules.

## Key Takeaways
- Remote MCP uses OAuth tokens; stdio relies on local trust.
- Validate the token, then check scope per tool.
- Use per-user identity and keep an audit log.

## Remember
Authenticate who is calling, then authorize each tool call inside the server.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MCP specification: Authorization (OAuth flow)](https://modelcontextprotocol.io/specification/2025-11-25/basic/authorization) · credit: Model Context Protocol project
- [Scalekit: MCP auth overview (end-to-end sequence diagram)](https://docs.scalekit.com/guides/mcp/overview/) · credit: Scalekit
