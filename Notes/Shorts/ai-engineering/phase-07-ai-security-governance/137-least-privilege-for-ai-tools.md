# Least Privilege for AI Tools

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#137)
- **Why it matters:** A hijacked model can only abuse the powers you gave it, so give it as little as possible.

## Overview
Least privilege means giving an agent the smallest key that does its job. A generic `run_sql` tool with broad credentials turns one injection into full database access.

## How It Works
- Prefer narrow tools (`get_order_status`) over generic ones (`run_sql`, shell, raw HTTP).
- Split read and write tools; make write tools rarer and gated.
- Scope credentials: read-only DB role, specific API scopes, short-lived tokens, the end user's identity instead of a shared superuser.
- Constrain arguments with schemas and allowlists (recipient domains, max amounts).

## Example
```python
def get_order_status(user_id: int, order_id: int) -> str:
    row = db_readonly.fetch(
        "SELECT status FROM orders WHERE id=%s AND user_id=%s",
        (order_id, user_id))
    return row["status"] if row else "not found"
```
- The model supplies `order_id`. `user_id` comes from the session, and the DB role is read-only.
- Even a hijacked model can only see the caller's own order status.

## Watch Out
- Inventory every tool and its credential, and delete unused ones.
- Cap tool calls and spend per session.

## Key Takeaways
- Assume the model can be tricked.
- Narrow tool plus weak credential beats broad tool plus strong one.
- The blast radius is whatever you granted.

## Remember
Give each AI tool the narrowest job and the weakest credential that still works.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [OWASP LLM06:2025 Excessive Agency (limit tool functions and permissions)](https://genai.owasp.org/llmrisk/llm062025) · credit: OWASP GenAI Security Project
- [Android Developers: mitigate excessive agency vulnerabilities](https://developer.android.com/privacy-and-security/risks/ai-risks/excessive-agency) · credit: Android Developers
