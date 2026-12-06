# Authentication and Authorization in MCP

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#126)
- **Why it matters:** An MCP server is a door into real systems; weak auth turns an AI integration into a data breach.

## Overview
Remote MCP servers can reach private data and perform actions, so they must know who is calling and what that caller may do. Without it, anyone who finds the endpoint, or any prompt-injected agent, gets full access. Authentication is who you are; authorization is what you may do.

## Diagram
```text
Client            MCP server              Auth server
  |-- get token (OAuth) ------------------->|
  |<-- access token (scopes: docs:read) ----|
  |-- request + Bearer token --->|
  |                  validate: signature, expiry, audience
  |                  check scope for THIS tool
  |<-- result or 403 ------------|
                     | server's own credentials
                     v
               downstream API
```
*Authenticate with a token, then authorize each tool call by scope.*

## How It Works
- **stdio servers:** run as a local subprocess; the MCP spec does not define auth for them. Credentials usually come from environment variables or config, and the process runs with the launching user's permissions.
- **HTTP servers:** the spec defines an OAuth-based flow; the client gets an access token and sends it as a bearer token. The spec has evolved across versions, so check the current one for details such as how server and authorization server roles split.
- The server must validate the token on every request: signature, expiry and audience meant for this server.
- Map token scopes to allowed tools and data, checked per tool and per resource inside the server, not in tool descriptions.
- No token passthrough: do not blindly forward the client's token downstream; use the server's own credentials or a properly exchanged token.

## Example
A scope check inside a tool, with a placeholder `ctx` carrying validated token claims (how it is populated depends on your framework):

```python
def delete_document(doc_id: str, ctx) -> str:
    if "docs:delete" not in ctx.scopes:
        raise PermissionError("Missing scope docs:delete")
    ...
```

A token with only `docs:read` can read, but this call is refused.

## Watch Out
- Use short-lived tokens, least-privilege scopes and HTTPS; never put secrets in tool descriptions or outputs.
- Use per-user identity so row-level access rules still apply downstream.
- Keep an audit log of who called which tool with what.
- Common mistake: one shared admin API key for all users behind the server.

## Remember
Authenticate who is calling, then authorize each tool call inside the server.

## Script Overview
- **Hook:** "A remote MCP server with no auth is an open door to your data."
  - Show: Face-to-camera, then a text overlay: 'anyone with the URL'.
- **Point 1:** "Authentication is who you are; authorization is what you may do."
  - Show: Two text labels side by side with those definitions.
- **Point 2:** "HTTP servers use OAuth bearer tokens, validated on every request."
  - Show: The Diagram, highlighting the token and validation lines.
- **Point 3:** "Map scopes to tools, and never pass the client's token downstream."
  - Show: The Diagram's downstream arrow labelled 'server's own credentials'.
- **Example:** "A delete tool refuses a token that only carries docs:read."
  - Show: The scope-check code block, highlighting the PermissionError line.
- **Takeaway:** "Authenticate the caller, then authorize every tool call inside the server."
  - Show: Face-to-camera with the Remember line as a text overlay.
