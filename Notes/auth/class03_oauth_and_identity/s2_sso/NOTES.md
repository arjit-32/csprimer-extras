# Single Sign-On (SSO)

## 1. Idea
- Log in **once** at an Identity Provider (IdP); many apps (Service Providers / Relying Parties) trust it.
- Flow (OIDC): app redirects to IdP, user logs in (MFA lives here), IdP redirects back with a code, app exchanges it for tokens.
- Benefits: one place for MFA, offboarding and audit; fewer passwords.

## 2. SAML vs OIDC
| | SAML 2.0 | OIDC |
| :--- | :--- | :--- |
| Format | XML assertions | JSON / JWT |
| Built on | Its own protocol | OAuth 2.0 |
| Typical use | Enterprise / legacy apps, browser only | Modern web, mobile, APIs |
| Risk | XML signature-handling bugs | Token validation mistakes |

Rule of thumb: OIDC for new apps; SAML when a customer or legacy app requires it.

## 3. Gotchas
- Validate signature, `aud` (token meant for **your** app), `iss`, `exp`.
- Single logout is hard: each app has its own session and lifetime.
- The IdP is a high-value target: protect it with MFA and monitoring.
- SCIM can auto-provision and deprovision users.

Demo: `node SsoDemo.js` (simplified HMAC assertion, real SSO uses asymmetric keys)
