# Multi-Tenant AI Architecture

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#187)
- **Why it matters:** SaaS and enterprise AI serve many customers on shared infrastructure, so one tenant must never affect or see another.

## Overview
A separate stack per customer is expensive. Sharing everything is risky. AI adds shared surfaces: prompts, retrieved documents, caches, embeddings, background workers and logs. A leak happens wherever tenant context gets dropped.

## Diagram
```text
 request + token --> auth --> tenant_id (from token only)
     |        |         |         |          |
 vector    cache     job       log tag    rate limit
 filter    key       payload   tenant=A   + quota
 tenant=A  A:...     {A}
```
*One verified tenant ID fans out to every shared surface.*

## How It Works
- Tenant ID comes from the verified auth token, never from user text or the model.
- Isolation models: shared tables with a tenant column, a schema or database per tenant, or fully separate deployments for strict customers.
- Carry the tenant ID through vector filters, cache keys, job payloads, file paths and logs.
- Per-tenant rate limits and usage tracking keep a noisy tenant from starving others and attribute cost.

## Example
```python
def search(query_vec, tenant_id):   # tenant_id from the auth token
    return index.query(query_vec, top_k=5,
                       filter={"tenant_id": tenant_id})
```
- Server code adds the filter, not the model or user. Forgetting it once is a cross-tenant leak.
- Test it: ingest "Project Falcon" for tenant A, ask as tenant B, assert it never appears. Run this through jobs and caches too.

## Watch Out
- Enforce tenancy in one shared data-access layer so nobody can forget it.
- Module-level caches or memoization shared across requests are a classic leak.

## Key Takeaways
- Every shared surface needs a verified tenant ID.
- Enforce it in server code, in one place.
- Automated cross-tenant tests are the best control.

## Remember
Any code path that loses the tenant ID is a leak.
