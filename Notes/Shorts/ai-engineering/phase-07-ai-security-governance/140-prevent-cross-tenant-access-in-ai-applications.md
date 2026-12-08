# Prevent Cross-Tenant Access in AI Applications

- **Series:** AI Engineering → Phase 7: AI Security & Governance (#140)
- **Why it matters:** In multi-tenant AI apps, one tenant's data leaking into another's answers is a severe, trust-ending incident.

## Overview
Cross-tenant leaks happen when shared vector indexes, caches or memory let tenant B retrieve tenant A's chunk or cached answer. Every record and cache key needs a tenant ID, and every query must filter on it using the server-side session.

## Diagram
```text
Tenant A request            Tenant B request
session.tenant = A          session.tenant = B
        \                       /
  vector query: filter tenant_id == session tenant
  cache key:    "<tenant_id>:<hash(query)>"
B asks for A's CANARY string -> must return nothing
```
*The server-side session picks the tenant; the model never does.*

## How It Works
- Tag every chunk, row, memory entry and log with `tenant_id` at write time.
- Take `tenant_id` from the authenticated session; ignore any tenant value in prompts or tool arguments.
- Filter inside the database or vector query. For stricter isolation use separate namespaces, indexes or databases.
- Put `tenant_id` in every cache key, semantic caches included.

## Example
```python
def search(session, query):
    return vector_db.query(query, top_k=5,
                           filter={"tenant_id": session.tenant_id})

cache_key = f"{session.tenant_id}:{sha256(query.encode()).hexdigest()}"
```
- If the model could pass the tenant as an argument, an injection could switch tenants.

## Watch Out
- Filtering retrieval while sharing a semantic cache across tenants is the classic leak.
- Plant a canary string in tenant A and test in CI that tenant B can never surface it.

## Key Takeaways
- Tenant comes from the session, never the model.
- Tag every record and cache key.
- Prove isolation with canary tests.

## Remember
The tenant ID comes from the session, goes on every record and cache key, and is never chosen by the model.
