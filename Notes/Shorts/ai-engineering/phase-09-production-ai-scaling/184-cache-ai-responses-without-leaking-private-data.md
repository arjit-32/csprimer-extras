# Cache AI Responses Without Leaking Private Data

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#184)
- **Why it matters:** A cache that ignores who is asking can show one user another user's confidential answer.

## Overview
Caching saves money and latency, but AI answers depend on who is asking: their permissions, tenant and the documents they may see. A cache keyed only on the question would serve an HR answer to someone not allowed to see it.

## Diagram
```text
 question --+
 tenant   --+                              +-------+
 scope    --+--> normalize + hash --> key -> | Cache | hit  -> answer
 model    --+                              +-------+ miss -> LLM
 prompt v --+

 User A (HR scope)    -> key 9f3a...  (HR answer)
 User B (no HR scope) -> key 41c7...  (different entry, no leak)
```
*Identity and versions are part of the key, so entries are never shared across scopes.*

## How It Works
- The key must contain everything that could change the answer: normalized question, model and version, prompt version, tenant ID and the user's permission scope.
- Never share entries across tenants; consider per-tenant cache namespaces.
- Skip caching answers containing personal data unless scoped to that user.
- Set short TTLs and invalidate when source documents or permissions change.
- Do not cache secrets or raw PII beyond need; encrypt the cache store and restrict access.

## Example
```python
import hashlib, json
def cache_key(q, tenant, scope, model, prompt_v):
    raw = json.dumps([q.strip().lower(), tenant, sorted(scope), model, prompt_v])
    return hashlib.sha256(raw.encode()).hexdigest()
```
Two users with different `scope` get different keys for the same question, and changing the model or prompt version invalidates old entries.

## Watch Out
- Treat a cache bug as a data breach risk; test cross-tenant and cross-permission cases explicitly.
- Invalidate on document updates and permission changes, not only on TTL.
- Prefer caching retrieval results or non-personal intermediate steps when full answers are risky.
- Semantic caching (matching similar questions) raises leak and wrong-answer risk; apply the same scoping.

## Remember
If permissions change the answer, permissions belong in the cache key.

## Script Overview
- **Hook:** "Your cache just served the HR answer to the wrong employee."
  - Show: face-to-camera with a text overlay: HR answer, wrong user
- **Point 1:** "Answers depend on who asks, so the cache key must include identity."
  - Show: the diagram, highlighting the two users getting different keys
- **Point 2:** "Include tenant, permission scope, model and prompt version in the key."
  - Show: the diagram, highlighting the five key inputs
- **Point 3:** "Invalidate when documents or permissions change, not only on TTL."
  - Show: text overlay: doc updated or permission revoked, then purge
- **Example:** "A hashed key over question, tenant, scope, model and prompt version."
  - Show: the cache_key code block
- **Takeaway:** "If permissions change the answer, they belong in the key."
  - Show: face-to-camera with the Remember line as text overlay
