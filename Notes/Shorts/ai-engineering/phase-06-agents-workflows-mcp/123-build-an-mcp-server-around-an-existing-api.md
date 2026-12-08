# Build an MCP Server Around an Existing API

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#123)
- **Why it matters:** Wrapping an API you already have is the most common way engineers first use MCP in real work.

## Overview
An MCP server can be an adapter: model-friendly tools on one side, your existing API on the other. Expose a few task-shaped tools, not your whole API.

## Diagram
```text
 AI app --MCP--> MCP server --HTTP--> Your API
 sees: get_leave_balance(employee_id)
 never sees: API key, raw endpoints, raw JSON
```
*The server keeps credentials on its side.*

## How It Works
- Pick a few high-value tasks, not a 1:1 copy of every endpoint.
- Write each as a typed function with a docstring; the SDK builds the schema and description.
- Call your API with credentials held by the server, and return compact results.
- Turn API errors into messages the model can act on.

## Example
Python SDK `FastMCP` (check your SDK version). The URL is fictional.
```python
mcp = FastMCP("hr-api")
@mcp.tool()
def get_leave_balance(employee_id: str) -> str:
    """Return remaining leave days for one employee."""
    r = httpx.get(f"https://hr.example.com/api/leave/{employee_id}", timeout=10)
    r.raise_for_status()
    return f"{employee_id} has {r.json()['days_left']} days left."
mcp.run()  # stdio by default
```

## Watch Out
- Keys stay in the server's environment, never in tool output. Add timeouts and rate-limit handling.
- Prefer task tools over `call_any_endpoint`, and gate write tools.

## Key Takeaways
- Wrap tasks, not endpoints.
- Credentials and validation live in the server.
- Return small, readable results.

## Remember
Wrap tasks, not endpoints: a small, safe, well-described tool surface beats a mirror of your API.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MCP docs: Build an MCP server (official tutorial)](https://modelcontextprotocol.io/docs/2025-06-18/develop/build-server) · credit: Model Context Protocol project
