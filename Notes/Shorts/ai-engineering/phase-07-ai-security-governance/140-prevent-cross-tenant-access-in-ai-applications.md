# Prevent Cross-Tenant Access in AI Applications

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#140)
- **Why it matters:** In multi-tenant AI apps, one tenant's data leaking into another's answers is a severe, trust-ending incident.

## Overview
Cross-tenant leaks happen when shared vector indexes, caches or memory let tenant B retrieve tenant A's chunk or cached answer. Every piece of data and cache key needs a tenant ID, and every query must filter on it using the server-side session.

## Diagram
```text
Tenant A request                  Tenant B request
 session.tenant = A                session.tenant = B
        |                                 |
        v                                 v
+--------------------------------------------------+
| vector query: filter tenant_id == session tenant |
+--------------------------------------------------+
| cache key:   "<tenant_id>:<hash(query)>"          |
+--------------------------------------------------+
| chunks A1 A2 A3 (tenant A) | chunks B1 B2 (tenant B)|
+--------------------------------------------------+
B asks for A's CANARY string -> must return nothing
```
*The server-side session picks the tenant; the model never does.*

## How It Works
- Tag every chunk, row, memory entry and log with tenant_id at write time.
- Derive tenant_id from the authenticated session; ignore any tenant value in prompts or tool arguments.
- Apply the filter inside the database or vector query. For stricter isolation use separate indexes, namespaces or databases per tenant.
- Include tenant_id in cache keys, including semantic and prompt caches you control.
- Test with canary documents: plant a unique string in tenant A and verify tenant B cannot surface it.

## Example
Output: a query from tenant B never returns tenant A's chunks or cached answers. `vector_db` stands in for your vector store client.

```python
def search(session, query):
    return vector_db.query(query, top_k=5,
                           filter={"tenant_id": session.tenant_id})

cache_key = f"{session.tenant_id}:{hash(query)}"
```

The tenant comes from the session. If the model could pass it as an argument, an injection could switch tenants.

## Watch Out
- Prefer database-enforced isolation (row-level security, separate namespaces) over app-level filters alone.
- Audit every shared component: caches, embeddings, fine-tuned models, agent memory, logs, analytics.
- Run automated cross-tenant canary tests in CI.
- Common mistake: filtering retrieval but sharing a semantic cache across tenants.

## Remember
The tenant ID comes from the session, goes on every record and cache key, and is never chosen by the model.

## Script Overview
- **Hook:** "Can one customer's AI answer leak another customer's data?"
  - Show: Face-to-camera, then two tenant names on screen.
- **Point 1:** "Tag every chunk, row, memory and cache entry with a tenant ID."
  - Show: The Diagram, highlighting the stored chunks by tenant.
- **Point 2:** "Take the tenant from the session, never from prompts or tool arguments."
  - Show: The Diagram's top, showing session.tenant feeding the query.
- **Point 3:** "Filter inside the query, key caches by tenant, and test with canary strings."
  - Show: The Diagram, highlighting the filter, the cache key and the canary line.
- **Example:** "Search filters on session.tenant_id, and the cache key starts with it."
  - Show: The Python code block.
- **Takeaway:** "The tenant ID comes from the session and is never chosen by the model."
  - Show: Face-to-camera with the Remember line as a text overlay.
