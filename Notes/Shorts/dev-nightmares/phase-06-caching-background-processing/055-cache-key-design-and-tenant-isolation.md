# We Cached the Wrong User's Data

- **Series:** Dev Nightmares → Phase 6 — Caching & Background Processing (#55)
- **Why it matters:** A cache key that leaves out user or tenant identity serves one customer's data to another.

## Overview
A cache key must include everything the response depends on. If it leaves out user or tenant identity, one customer's data is served to another.

## How It Works
- **Misconception:** The URL or resource ID is a good enough cache key.
- **Reality:** Include user, tenant, locale, permissions and query parameters.
- Caching `GET /me/orders` under the key `orders` serves the first user's response to everyone.
- The same risk applies to shared HTTP caches or CDNs when a personalized response lacks proper `Cache-Control: private` or `Vary`.

## Example
```js
// Wrong: same key for everyone
const key = 'orders';

// Right: scoped by tenant and user
const key = `tenant:${tenantId}:user:${userId}:orders:v1`;
```
Including tenant and user isolates entries; the version suffix lets you invalidate a whole key format later.

## Watch Out
- This is a data leak between users or tenants, a security incident and not just a bug.
- Check HTTP caching headers on personalized responses.

## Remember
Put every input that changes the response into the cache key.

## Script Overview
- **Hook:** "User B just saw User A's orders."
  - Show: Face to camera, overlay of two accounts with swapped data.
- **Point 1:** "The cache key was just 'orders', identical for everyone."
  - Show: Text overlay: key = 'orders' for both users.
- **Point 2:** "Put user, tenant, locale and permissions into the key."
  - Show: The Right key in the Example code block.
- **Point 3:** "CDNs need Cache-Control private or Vary for personalized responses."
  - Show: Overlay: 'Cache-Control: private'.
- **Example:** "A key scoped by tenant, user and version."
  - Show: The Wrong and Right keys in the Example block.
- **Takeaway:** "Every input that changes the response goes in the key."
  - Show: Remember line as text overlay.
