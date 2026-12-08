# How to Stop Cross-Tenant Data Leaks in RAG

- **Series:** AI Engineering → Phase 5: RAG & Enterprise Knowledge Systems (#102)
- **Why it matters:** In multi-tenant products, one customer's data surfacing for another is a severe breach.

## Overview
A SaaS assistant serves many customer companies. If tenant A's documents can ever be retrieved for tenant B, through a missing filter, shared cache or bug, that is a severe breach. Isolation needs a locked door, not a polite sign.

## Diagram
```text
 request --> auth --> tenant_id (from session)
                          |
              TenantSearch(A): forces filter tenant=A
                          |
     shared index (filter)  or  namespace A
     cache key = tenant:A:...   logs and jobs tenant-scoped too
```
*Tenant ID comes from the session and is forced into every search and cache key.*

## How It Works
- Tag every chunk with a mandatory tenant ID at ingestion.
- Derive the tenant from the authenticated session, never from user input.
- Isolate with a namespace or index per tenant (stronger) or a forced filter on a shared index (cheaper, needs care).
- Wrap search so it cannot run without a tenant, and put the tenant in cache keys, logs and queues.

## Example
```python
class TenantSearch:
    def __init__(self, index, tenant_id):
        self.index, self.tenant_id = index, tenant_id
    def query(self, vec, k=5, **filters):
        filters["tenant"] = self.tenant_id      # always overrides caller
        return self.index.query(vec, top_k=k, filter=filters)
```

## Watch Out
- Cache keys without a tenant ID are the classic leak, and so is a tenant filter in the API but not in a background or admin path.
- Test with canary text: ingest a unique sentence for tenant A and confirm tenant B never gets it.

## Key Takeaways
- Make isolation structural, not a convention.
- Tenant ID comes from the session and reaches every layer.
- Prove it with canary tests.

## Remember
Make tenant isolation structural, and prove it with canary tests across retrieval, caches, logs and jobs.
