# Auth Notes

Short notes with one runnable demo per topic. Each topic folder has a `NOTES.md` and a demo file. They complement the longer auth articles (`auth-*.md`).

## Roadmap

| Class | Module | Topics |
| :--- | :--- | :--- |
| **01** | `class01_foundations` | AuthN vs AuthZ & Identity Lifecycle (factors, MFA, passkeys), Password Handling |
| **02** | `class02_sessions_and_tokens` | Sessions, Token Auth & JWT, Cookie Security / CSRF / XSS |
| **03** | `class03_oauth_and_identity` | OAuth 2.0, OIDC & Authorization Code + PKCE, SSO (SAML vs OIDC) |
| **04** | `class04_access_control` | Least Privilege, RBAC vs ABAC, IDOR |

## Quick Start

```bash
# Node.js 22+, plain CommonJS, built-in modules only, no npm packages needed
node class02_sessions_and_tokens/s2_jwt/JwtDemo.js
```

Order: this series comes after Express, SQL and MongoDB in the course (real login needs a user store). Prerequisites: `../nodejs` (`crypto`, `http`, Buffers) and `../expressjs` (middleware, cookies).
Demos are for learning. In production use vetted libraries (`jose`, `argon2`, `express-session`, OIDC clients) and always HTTPS.
