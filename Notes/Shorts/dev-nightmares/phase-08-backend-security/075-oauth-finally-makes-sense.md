# OAuth Finally Makes Sense

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#75)
- **Why it matters:** OAuth is behind every "Sign in with Google" and API integration, and it is widely misunderstood.

## Overview
OAuth 2.0 is a delegated authorization framework: an app gets limited access to your data on another service without seeing your password. It powers "Sign in with Google" and API integrations, and is widely misunderstood.

## Diagram
```text
 User          App           Auth server        API
  |  click login |                |              |
  |------------->|                |              |
  |<-- redirect to /authorize ----|              |
  |--- log in + approve scopes -->|              |
  |<-- redirect back, ?code=abc --|              |
  |------------->|-- code+secret->|              |
  |              |<-access_token--|              |
  |              |---- Bearer token ------------>|
```
*Authorization Code flow: the password is typed only at the auth server.*

## How It Works
- Misconception: OAuth is a login protocol, or means giving apps my password.
- Roles: resource owner (you), client (the app), authorization server (e.g. Google), resource server (the API).
- Authorization Code flow: app redirects you, you log in and approve scopes, you return with a short-lived code, the backend swaps it for an access token (client secret, or PKCE for public clients).
- OAuth is about access, not identity; OpenID Connect on top adds an ID token saying who the user is.
- Use PKCE and validate `state` to prevent CSRF.

## Example
```text
1. App  -> redirect to /authorize?client_id=...&scope=read:email&state=xyz
2. User logs in, approves
3. Redirect back: /callback?code=abc&state=xyz
4. App backend -> POST /token (code, secret) -> access_token
5. App -> API with Authorization: Bearer <access_token>
```
The password is only typed at the authorization server; the code is a one-time handoff; the token is limited to approved scopes.

## Watch Out
- Using OAuth as authentication without OpenID Connect, skipping `state`, or weak redirect URI validation leads to account takeover bugs.
- Don't confuse OAuth (authorization) with OIDC (login).

## Remember
OAuth gives apps scoped access without sharing passwords; OIDC is what adds login.

## Script Overview
- **Hook:** "OAuth is not about logging in; it's about letting an app act for you."
  - Show: Face-to-camera, then a text overlay: "OAuth != login".
- **Point 1:** "The app sends you to Google, where you log in and approve scopes."
  - Show: The Diagram: first three arrows between user, app and auth server.
- **Point 2:** "Google sends back a one-time code, which the backend swaps for a token."
  - Show: Diagram: highlight the code arrow, then the access_token arrow.
- **Point 3:** "The app never sees your password; the token only has approved scopes."
  - Show: Diagram: highlight the note that the password is typed only at the auth server.
- **Example:** "The five-step flow: authorize, callback, token, then the API call."
  - Show: The code block in Example, revealing one numbered step at a time.
- **Takeaway:** "OAuth is delegated access; the login part is OpenID Connect."
  - Show: Face-to-camera with the Remember line as a text overlay.
