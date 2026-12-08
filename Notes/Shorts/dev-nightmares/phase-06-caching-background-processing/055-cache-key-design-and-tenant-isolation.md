# We Cached the Wrong User's Data

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#55)
- **Why it matters:** A cache key that leaves out user or tenant identity serves one customer's data to another.

## Overview
A cache key must include everything the response depends on. If it leaves out user or tenant identity, one customer's data is served to another.

## Diagram
```text
 Alice --> GET /me/orders --> key "orders" --> miss, caches Alice's data
 Bob   --> GET /me/orders --> key "orders" --> HIT: Bob sees Alice's orders
```
*A shared key turns a cache hit into a data leak.*

## How It Works
- Include user, tenant, locale, permissions and query parameters in the key.
- Caching `GET /me/orders` under the key `orders` serves the first user's response to everyone.
- Shared HTTP caches and CDNs carry the same risk if a personalized response lacks proper `Cache-Control: private` or `Vary`.

## Example
```js
// Wrong: same key for everyone
const key = 'orders';

// Right: scoped by tenant and user
const key = `tenant:${tenantId}:user:${userId}:orders:v1`;
```
- The `v1` suffix lets you invalidate a whole key format later.

## Watch Out
- This is a data leak, a security incident and not just a bug.
- Check HTTP caching headers on personalized responses.

## Key Takeaways
- The key must carry every input that changes the response.
- Always scope by tenant and user.
- A wrong key leaks data.

## Remember
Put every input that changes the response into the cache key.
