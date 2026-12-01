# Token Auth and JWT

## 1. Tokens vs Sessions
- Session: id points to server state (stateful, easy to revoke).
- Token: client carries signed claims, server keeps no state (stateless, hard to revoke before expiry).

## 2. JWT Shape
`header.payload.signature`, each part base64url. Signature = `HMAC(secret, header.payload)` for HS256.
- Header: `{"alg":"HS256","typ":"JWT"}`. Payload: claims like `sub`, `exp`, `iat`, `aud`, `iss`.
- **Signed, not encrypted.** Anyone can read the payload, so keep secrets out of it.
- HS256 = shared secret. RS256/ES256/EdDSA = private key signs, public key verifies.

## 3. Verify Properly
```js
jwt.verify(token, secret, { algorithms: ["HS256"], issuer: "my-app", audience: "my-api" });
```
- **Pin `algorithms`.** Never trust the token's own `alg` (`alg=none`, RS256-to-HS256 confusion).
- `decode` does not verify. Only `verify` does.
- Check `exp`, `iss`, `aud`. Use a long random secret, kept in env.
- Roles inside a JWT stay stale until it expires.

## 4. Lifetimes and Refresh Tokens
- Access token: short (5-15 min). Refresh token: longer, stored server-side.
- **Rotate** the refresh token on every use; if an old one is reused, revoke the whole family.
- Deleting the client copy on logout does not invalidate a stolen token.
- Storage: avoid `localStorage` (XSS can read it). Prefer an HttpOnly Secure SameSite cookie, or memory for the access token.

## 5. Use a Library
The demo builds HS256 by hand only to show the structure. In production use `jose` or `jsonwebtoken`.

Demo: `node JwtDemo.js`
