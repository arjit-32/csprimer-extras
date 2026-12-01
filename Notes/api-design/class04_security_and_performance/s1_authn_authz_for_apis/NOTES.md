# AuthN & AuthZ for APIs

## 1. Credential Types
| Type | Use | Note |
|---|---|---|
| API key | identify a **project/app** (server-to-server) | long-lived; identifies the caller, not a user |
| Bearer token | `Authorization: Bearer <token>` | whoever holds it is trusted: HTTPS only |
| OAuth 2.0 access token | **user-delegated**, limited access | short-lived + refresh token |
- Authentication (who are you) first, then authorization (what may you do).

## 2. Scopes vs Roles
- **Scope**: what a token may do (`orders:read`), chosen at consent. **Role**: what a user is (`admin`), assigned by the system.
- Check both: token has the scope **and** the user may access this object.

## 3. 401 vs 403 vs 404
| Code | Meaning |
|---|---|
| 401 | no / invalid / expired credentials (send `WWW-Authenticate`) |
| 403 | authenticated, but not allowed |
| 404 | use instead of 403 to hide that a resource exists |

## 4. Token Lifetimes and Key Storage
- Access tokens: minutes to ~1h. Refresh tokens: days, rotated, revocable.
- Generate keys with `crypto.randomBytes`; store only a **hash**; compare with `timingSafeEqual`.
- Show a key once at creation; allow rotation and revocation. Never put keys in URLs (they leak into logs).

Demo: `node BearerScopeDemo.js`
