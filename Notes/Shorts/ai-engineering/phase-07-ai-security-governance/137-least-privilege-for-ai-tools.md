# Least Privilege for AI Tools

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#137)
- **Why it matters:** A hijacked model can only abuse the powers you gave it, so give it as little as possible.

## Overview
Least privilege means giving an agent the smallest key that does its job. Teams hand agents generic run_sql or send_email tools with broad credentials for convenience, so one injection equals full database or mailbox access. Assume the caller can be tricked.

## How It Works
- Prefer narrow purpose-built tools (get_order_status) over generic ones (run_sql).
- Use separate read and write tools; make write tools rarer and gated.
- Scope credentials to the minimum: read-only DB role, specific API scopes, short-lived tokens.
- Run tools as the end user's identity, not a shared superuser.
- Constrain arguments with schemas and allowlists (recipient domains, max amounts).

## Example
Output: a status only for the caller's own orders, with no way to touch other tables. The model supplies order_id, but user_id comes from the session and the DB role is read-only.

```python
def get_order_status(user_id: int, order_id: int) -> str:
    row = db_readonly.fetch(
        "SELECT status FROM orders WHERE id=%s AND user_id=%s",
        (order_id, user_id))
    return row["status"] if row else "not found"
```

## Watch Out
- Inventory every tool and its credential; delete unused ones.
- Short-lived, per-request tokens beat long-lived shared keys.
- Rate limit and cap per-session tool calls and spend.
- Common mistake: a generic SQL, shell or HTTP tool because it is quicker to build.

## Remember
Give each AI tool the narrowest job and the weakest credential that still works.

## Script Overview
- **Hook:** "Why does handing your agent a run_sql tool end badly?"
  - Show: Face-to-camera, then a text overlay: 'run_sql' with a warning icon.
- **Point 1:** "Prefer narrow, purpose-built tools over generic ones."
  - Show: Text overlay: 'get_order_status' versus 'run_sql'.
- **Point 2:** "Separate read and write tools, and gate the writes."
  - Show: Two text columns: read tools, write tools (gated).
- **Point 3:** "Use the weakest credential: read-only role, short-lived tokens, the user's identity."
  - Show: Text overlay list of those three credential limits.
- **Example:** "The model supplies order_id; user_id comes from the session on a read-only role."
  - Show: The Python code block, highlighting user_id in the query.
- **Takeaway:** "Give each AI tool the narrowest job and the weakest credential that works."
  - Show: Face-to-camera with the Remember line as a text overlay.
