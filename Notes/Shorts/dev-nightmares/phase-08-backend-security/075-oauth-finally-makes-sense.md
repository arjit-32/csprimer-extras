# OAuth Finally Makes Sense

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#75)
- **Why it matters:** OAuth is behind every "Sign in with Google" and API integration, and it is widely misunderstood.

## Overview
OAuth 2.0 is a delegated authorization framework: an app gets limited access to your data on another service without seeing your password. It powers "Sign in with Google" and API integrations.

## Diagram
```text
 User          App           Auth server        API
  |  click login |                |              |
  |<-- redirect to /authorize ----|              |
  |--- log in + approve scopes -->|              |
  |<-- redirect back, ?code=abc --|              |
  |              |-- code+secret->|              |
  |              |<-access_token--|              |
  |              |---- Bearer token ------------>|
```
*Authorization Code flow: the password is typed only at the auth server.*

## How It Works
- Roles: resource owner (you), client (the app), authorization server (e.g. Google), resource server (the API).
- You approve scopes, return with a short-lived code, and the backend swaps it for an access token (client secret, or PKCE).
- OAuth is about access, not identity; OpenID Connect on top adds an ID token saying who the user is.
- Validate `state` to prevent CSRF.

## Example
```text
1. App  -> /authorize?client_id=...&scope=read:email&state=xyz
2. User logs in, approves
3. Redirect: /callback?code=abc&state=xyz
4. App backend -> POST /token (code, secret) -> access_token
5. App -> API with Authorization: Bearer <access_token>
```

## Watch Out
- Using OAuth as login without OpenID Connect, skipping `state`, or weak redirect URI checks lead to account takeover.

## Key Takeaways
- OAuth grants scoped access without sharing passwords.
- The code is a one-time handoff; the token is limited to approved scopes.
- Use OIDC when you need login.

## Remember
OAuth gives apps scoped access without sharing passwords; OIDC is what adds login.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Auth0 docs: Authorization Code flow sequence diagram](https://auth0.com/docs/get-started/authentication-and-authorization-flow/authorization-code-flow) · credit: Auth0 / Okta
