# OAuth 2.0, OIDC and Authorization Code + PKCE

## 1. Concepts
- **OAuth 2.0** = delegated **authorization**: an app gets limited access to your data without your password.
- **OIDC** = identity layer on OAuth: adds the **ID token** (a JWT) so the app knows who logged in.
- Roles: user, client (your app), authorization server (IdP), resource server (API).

| Token | For | Do not |
| :--- | :--- | :--- |
| ID token | The client, to learn who the user is | Send it to APIs |
| Access token | The API | Treat it as proof of identity |

## 2. Authorization Code Flow with PKCE
1. App makes `code_verifier` (random), `code_challenge = BASE64URL(SHA256(verifier))`, plus `state` and `nonce`.
2. Redirect to `/authorize` with `response_type=code`, `scope=openid`, `state`, `nonce`, `code_challenge`, `code_challenge_method=S256`.
3. User logs in; provider redirects back with `code` and `state`.
4. App checks `state`, then POSTs (form-encoded) `code` + `code_verifier` to `/token`.
5. App verifies the ID token: signature (JWKS), `iss`, `aud` = your client id, `exp`, `nonce`.

## 3. Gotchas
- PKCE for **all** clients (OAuth 2.1 direction). Implicit flow and password grant are deprecated.
- `state` blocks login CSRF; `nonce` blocks ID-token replay; `redirect_uri` must match exactly.
- Identify users by `sub`, not email.
- Use a maintained library for verification. Never trust `jwt.decode` alone.
- After login, create your own session (regenerate id).

Demo: `node PkceDemo.js`
