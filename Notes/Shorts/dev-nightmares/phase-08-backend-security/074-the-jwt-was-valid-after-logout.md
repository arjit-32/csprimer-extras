# The JWT Was Valid After Logout

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#74)
- **Why it matters:** Stateless tokens can't be "deleted" server-side, so logout and revocation need a deliberate design.

## Overview
A JWT is self-contained, so the server can't "delete" it. Logging out on the client only removes the client's copy; a copied token keeps working until it expires.

## How It Works
- Misconception: logout invalidates the JWT.
- Reality: the server verifies the signature and `exp` claim and stores nothing, so there is no server-side logout.
- Common design: short-lived access tokens (minutes) plus a longer-lived refresh token stored server-side that can be revoked or rotated.
- For immediate revocation you need state: a denylist of token IDs (`jti`) with expiry (often Redis), or a per-user token version.
- That adds a lookup and trades away some of the stateless benefit.

## Example
```js
// logout: deny this token until it would have expired anyway
const { jti, exp } = req.auth;
await redis.set(`deny:${jti}`, '1', 'EXAT', exp);

// in auth middleware
if (await redis.get(`deny:${payload.jti}`)) return res.sendStatus(401);
```
Logout stores the `jti` in Redis until `exp`; middleware checks the denylist after verifying the signature, and the entry expires on its own.

## Watch Out
- A stolen token keeps working after logout or password change for its whole lifetime.
- Denylists reintroduce server-side state.

## Remember
JWTs can't be revoked on their own, so keep them short-lived and add revocation if you need it.

## Script Overview
- **Hook:** "The user logged out, and the JWT still worked."
  - Show: Face-to-camera, then a terminal calling an API with the old token and getting 200.
- **Point 1:** "The server only checks signature and expiry; it stores nothing."
  - Show: Text overlay: "signature OK + exp OK = valid".
- **Point 2:** "Logout deletes your copy, but a stolen copy still works."
  - Show: Split screen: browser with token deleted, terminal reusing the copied token.
- **Point 3:** "Use short-lived tokens, revocable refresh tokens, or a denylist."
  - Show: Text overlay listing the three options.
- **Example:** "A Redis denylist keyed by `jti`, checked in middleware."
  - Show: The code block in Example; highlight the `deny:${jti}` lines.
- **Takeaway:** "Stateless means you can't take it back, so plan for that."
  - Show: Face-to-camera with the Remember line as a text overlay.
