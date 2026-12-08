# Cache AI Responses Without Leaking Private Data

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#184)
- **Why it matters:** A cache that ignores who is asking can show one user another user's confidential answer.

## Overview
Caching saves money and latency, but AI answers depend on who asks: their permissions, tenant and visible documents. A cache keyed only on the question would serve an HR answer to someone not allowed to see it.

## Diagram
```text
 question + tenant + scope + model + prompt version
        --> normalize + hash --> key --> cache: hit -> answer / miss -> LLM

 HR user       -> key 9f3a...  (HR answer)
 non-HR user   -> key 41c7...  (separate entry, no leak)
```
*Identity and versions are part of the key.*

## How It Works
- The key holds everything that can change the answer: normalized question, model, prompt version, tenant and permission scope.
- Never share entries across tenants. Use per-tenant namespaces.
- Use short TTLs and invalidate when documents or permissions change.
- Do not cache raw PII or secrets beyond need. Encrypt and restrict the store.

## Example
```python
def cache_key(q, tenant, scope, model, prompt_v):
    raw = json.dumps([q.strip().lower(), tenant, sorted(scope), model, prompt_v])
    return hashlib.sha256(raw.encode()).hexdigest()
```
- Different `scope` gives a different key for the same question. A new model or prompt version invalidates old entries.

## Watch Out
- Treat a cache bug as a data breach. Test cross-tenant and cross-permission cases.
- Semantic caching (similar questions match) needs the same scoping, plus a strict similarity threshold.

## Key Takeaways
- If permissions change the answer, they belong in the key.
- Invalidate on data and permission changes, not just TTL.
- When full answers are risky, cache retrieval or other non-personal steps.

## Remember
If permissions change the answer, permissions belong in the cache key.
