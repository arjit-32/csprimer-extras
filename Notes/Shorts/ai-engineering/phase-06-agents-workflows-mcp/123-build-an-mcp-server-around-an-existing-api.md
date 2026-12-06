# Build an MCP Server Around an Existing API

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#123)
- **Why it matters:** Wrapping an API you already have is the most common way engineers first use MCP in real work.

## Overview
An MCP server can wrap an existing API so AI apps can use it. It is an adapter: model-friendly tools on one side, your API on the other. Expose a few task-shaped tools, not your whole API.

## Diagram
```text
+--------+   MCP    +--------------------+  HTTP  +----------+
| AI app |--------->| MCP server         |------->| Your API |
| (model)|<---------| - typed tools      |<-------| (HR)     |
+--------+  result  | - holds API key    |  JSON  +----------+
                    | - validates, trims |
                    +--------------------+
Model sees: get_leave_balance(employee_id)
Model never sees: API key, raw endpoints, raw JSON
```
*The MCP server is an adapter that keeps credentials on its side.*

## How It Works
- Pick a few high-value tasks, not a 1:1 copy of every endpoint.
- Write each as a typed function with a clear docstring; the SDK derives the schema and description from them.
- Inside, call your API with credentials held by the server, not the model.
- Return compact, readable results and turn API errors into messages the model can act on.
- Choose stdio for local use or Streamable HTTP for shared use, and validate inputs and enforce permissions in the server (#111, #112).

## Example
Using the Python SDK's `FastMCP` helper (per current SDK docs; check your version). The URL is fictional.

```python
import httpx
from mcp.server.fastmcp import FastMCP

mcp = FastMCP("hr-api")

@mcp.tool()
def get_leave_balance(employee_id: str) -> str:
    """Return the remaining leave days for one employee."""
    r = httpx.get(f"https://hr.example.com/api/leave/{employee_id}", timeout=10)
    r.raise_for_status()
    return f"{employee_id} has {r.json()['days_left']} days left."

mcp.run()  # stdio by default
```

The type hints and docstring become the tool's schema and description.

## Watch Out
- Keep API keys in the server's environment or secret store, never in tool output.
- Add timeouts, limited retries and rate-limit handling.
- Prefer task-level tools (`get_leave_balance`) over raw passthrough (`call_any_endpoint`), and keep read and write tools separate, with writes gated.
- Common mistake: returning the whole raw API response and flooding the context.

## Remember
Wrap tasks, not endpoints: a small, safe, well-described tool surface beats a mirror of your API.

## Script Overview
- **Hook:** "Your company already has APIs. How do you hand them to an AI app?"
  - Show: Face-to-camera, then your terminal with a curl call to an API.
- **Point 1:** "An MCP server is an adapter between model-friendly tools and your API."
  - Show: The Diagram, tracing the arrows left to right.
- **Point 2:** "Expose a few task-shaped tools, not a copy of every endpoint."
  - Show: Text overlay: 'get_leave_balance' versus 'call_any_endpoint' with a cross.
- **Point 3:** "The server holds credentials, validates inputs and trims the results."
  - Show: The Diagram's middle box, highlighting the key and validation lines.
- **Example:** "One decorated Python function becomes a tool, schema and description included."
  - Show: The FastMCP code block, highlighting the type hints and docstring.
- **Takeaway:** "Wrap tasks, not endpoints."
  - Show: Face-to-camera with the Remember line as a text overlay.
