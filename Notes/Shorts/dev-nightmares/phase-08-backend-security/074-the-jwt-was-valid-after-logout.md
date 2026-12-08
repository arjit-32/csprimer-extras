# The JWT Was Valid After Logout

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#74)
- **Why it matters:** Stateless tokens can't be "deleted" server-side, so logout and revocation need a deliberate design.

## Overview
A JWT is self-contained, so the server can't "delete" it. Logging out on the client only removes the client's copy; a copied token keeps working until it expires.

## How It Works
- The server verifies the signature and `exp` and stores nothing, so there is no server-side logout.
- Common design: short-lived access tokens (minutes) plus a longer-lived refresh token stored server-side that can be revoked or rotated.
- For immediate revocation you need state: a denylist of token IDs (`jti`) with expiry, often in Redis, or a per-user token version.
- That adds a lookup and trades away some of the stateless benefit.

## Example
```js
// logout: deny this token until it would have expired anyway
await redis.set(`deny:${jti}`, '1', 'EXAT', exp);

// auth middleware, after verifying the signature
if (await redis.get(`deny:${payload.jti}`)) return res.sendStatus(401);
```
- The entry expires on its own at `exp`.

## Watch Out
- A stolen token keeps working after logout or password change for its whole lifetime.
- Denylists reintroduce server-side state.

## Key Takeaways
- Logout on the client does not kill a JWT.
- Keep access tokens short-lived and refresh tokens revocable.
- Add a denylist only when you need instant revocation.

## Remember
JWTs can't be revoked on their own, so keep them short-lived and add revocation if you need it.
