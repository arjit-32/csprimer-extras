# How to Stop Cross-Tenant Data Leaks in RAG

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#102)
- **Why it matters:** In multi-tenant products, one customer's data surfacing for another is a severe breach.

## Overview
A SaaS knowledge assistant serves many customer companies. If tenant A's documents can ever be retrieved for tenant B, through a missing filter, shared cache or shared index bug, that is a severe data breach. Isolation needs a locked door, not a polite sign.

## Diagram
```text
 request --> auth --> tenant_id (from session)
                          |
                          v
                +-------------------+
                | TenantSearch(A)   |  forces filter tenant=A
                +---------+---------+
                          v
   shared index (tenant=A | tenant=B | ...)  or  namespace A
                          v
   cache key = tenant:A:...   logs / jobs also tenant-scoped
```
*Tenant ID comes from the session and is forced into every search and cache key.*

## How It Works
- Tag every chunk with a tenant ID at ingestion; make it mandatory.
- Derive the tenant ID from the authenticated session, never from user input.
- Enforce isolation with a separate index or namespace per tenant (stronger) or a mandatory tenant filter on a shared index (cheaper, needs care).
- Wrap the search function so it cannot be called without a tenant ID.
- Extend isolation to caches, logs, queues and embedding storage; put tenant ID in cache keys.

## Example
```python
class TenantSearch:
    def __init__(self, index, tenant_id):
        self.index, self.tenant_id = index, tenant_id
    def query(self, vec, k=5, **filters):
        filters["tenant"] = self.tenant_id      # always overrides caller
        return self.index.query(vec, top_k=k, filter=filters)
```
Code can only get a search object bound to one tenant, and the override ignores any caller-supplied tenant value.

## Watch Out
- Per-tenant namespaces isolate better but add overhead at many tenants; shared index plus filters is cheaper but one bug can leak.
- Test with canary text: ingest a unique sentence for tenant A and confirm tenant B never gets it.
- Cache keys without tenant ID are a classic leak; full-prompt logging can spread tenant data.
- Common mistake: tenant filter in the API but not in a background or admin path.

## Remember
Make tenant isolation structural, and prove it holds in retrieval, caches, logs and jobs with canary tests.

## Script Overview
- **Hook:** "Customer A gets an answer containing Customer B's contract."
  - Show: Face to camera, then a text overlay: tenant A / tenant B.
- **Point 1:** "One forgotten filter, shared cache or admin path can leak across tenants."
  - Show: Text overlay listing filter, cache, admin path.
- **Point 2:** "Tag chunks with tenant ID, take the tenant from the session, and use namespaces or forced filters."
  - Show: The Diagram, from session to TenantSearch.
- **Point 3:** "Put tenant ID in every cache key, and check background jobs too."
  - Show: The Diagram's cache and jobs line.
- **Example:** "A search wrapper bound to one tenant overrides any filter the caller passes."
  - Show: The TenantSearch code block, highlighting the override line.
- **Takeaway:** "Make tenant isolation structural, and prove it holds with canary tests."
  - Show: Face to camera with the line as a text overlay.
