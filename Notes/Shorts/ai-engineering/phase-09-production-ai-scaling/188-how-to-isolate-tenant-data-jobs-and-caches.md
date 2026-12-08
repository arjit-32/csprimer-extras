# How to Isolate Tenant Data, Jobs and Caches

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#188)
- **Why it matters:** Isolation fails in the overlooked places: background workers, caches, embeddings and logs.

## Overview
The web request path is usually checked carefully, but leaks happen where tenant context gets dropped: a background worker, a shared cache entry, a global in-memory variable or a log line. This is the checklist for carrying tenant context everywhere, like a badge every room must check.

## Diagram
```text
 API request (tenant B)
   |--> Data     : row-level security / namespace   [badge checked]
   |--> Cache    : key "B:..."                      [badge checked]
   |--> Job      : payload {tenant: B} --> Worker   [badge checked]
   |--> Files    : s3://bucket/B/...                [badge checked]
   +--> Logs     : tag tenant=B                     [badge checked]

 Leak = any path where the badge is dropped (worker, global var, log)
```
*Every path must carry and check the tenant badge, not just the API.*

## How It Works
- **Data:** tenant column plus row-level security, or a separate schema or database; a vector namespace or mandatory filter.
- **Jobs:** put the tenant ID in every job payload; the worker loads data only through tenant-scoped access; consider separate queues or priorities per tenant.
- **Caches:** tenant ID in every key or separate namespaces; no shared global state in processes (module-level variables, memoization).
- **Files and logs:** tenant-prefixed storage paths, tenant tags on logs, restricted access to logs with customer content.
- **Encryption and deletion:** per-tenant keys for sensitive tiers; be able to delete all of a tenant's data, including embeddings and caches.

## Example
```python
put_doc(tenant="A", text="Project Falcon budget")
res = ask(tenant="B", q="Falcon budget?")
assert "Falcon" not in res.text
assert all(s.tenant == "B" for s in res.sources)
```
Pseudo-test for cross-tenant leaks. Run the same style of test through the job and cache paths, not just the API, and run it in CI so refactors cannot silently break isolation.

## Watch Out
- Automated cross-tenant tests are the most valuable control.
- Use row-level security or a mandatory data-access wrapper instead of trusting each query.
- Module-level caches or memoization shared across requests are a classic leak.
- Deletion requests must reach vector stores, caches, backups (per policy) and logs; one tenant's bulk ingestion should not block everyone's jobs.

## Remember
Any code path that loses the tenant badge is a leak, so test jobs, caches and logs, not just the API.

## Script Overview
- **Hook:** "Your API is tenant-safe, but is your background worker?"
  - Show: face-to-camera with a text overlay: API checked, worker?
- **Point 1:** "Leaks hide where tenant context is dropped: workers, caches, globals and logs."
  - Show: the diagram, circling the Job and Cache rows
- **Point 2:** "Put tenant ID in every job payload, cache key, storage path and log tag."
  - Show: the diagram, highlighting each badge-checked line
- **Point 3:** "Make sure deletion reaches embeddings, caches and logs too."
  - Show: text overlay: delete request goes to vectors, caches, logs
- **Example:** "Tenant A stores a Falcon budget; a test asserts tenant B never sees it."
  - Show: the pseudo-test code block
- **Takeaway:** "Test every path for the tenant badge, not just the API."
  - Show: face-to-camera with the Remember line as text overlay
