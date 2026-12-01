# Sessions (Server-Side State)

## 1. How It Works
1. Login succeeds, server creates a random session id and stores `{ userId }` server-side.
2. Browser gets the id in a cookie and sends it back automatically.
3. Server looks the id up on each request. Logout deletes the record.

## 2. Cookie Flags
| Flag | Why |
| :--- | :--- |
| `HttpOnly` | JavaScript cannot read the cookie (limits theft via XSS) |
| `Secure` | Sent over HTTPS only |
| `SameSite=Lax` | Not sent on most cross-site requests (helps with CSRF, not a full defence) |
| `Max-Age` | Bounds the session lifetime |

## 3. Essentials
- Id: at least 128 random bits (`crypto.randomBytes(32)`), never sequential.
- **Regenerate the id on login** (and privilege change). Otherwise an attacker who planted an id before login (session fixation) shares your session.
- Logout = delete server record **and** clear cookie. Use POST, not GET.
- `express-session`: secret from env, not code; `MemoryStore` is dev only (use Redis/DB); behind a proxy set `trust proxy`.

```js
req.session.regenerate(() => { req.session.userId = user.id; res.sendStatus(200); });
```

## 4. Trade-offs
- Easy to revoke, small cookie. Needs shared storage when you scale to many servers.

Demo: `node SessionDemo.js`
