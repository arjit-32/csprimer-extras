# CSRF Hit Our State-Changing Endpoint

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#78)
- **Why it matters:** Browsers attach cookies automatically, so another site can trigger actions as your logged-in user.

## Overview
Cross-Site Request Forgery abuses cookie authentication: browsers attach cookies automatically, so another site can trigger actions as your logged-in user.

## Diagram
```text
1. user logs in at bank.com --> browser stores cookie sid=...
2. user opens evil.com (hidden form: POST bank.com/transfer)

 evil.com --auto-submit--> bank.com/transfer
                              ^ browser attaches the cookie itself
 bank.com sees a valid session and obeys
 defenses: SameSite cookie, CSRF token, Origin check
```
*The forged request looks valid because the browser adds the cookie.*

## How It Works
- A logged-in `bank.com` user visits `evil.com`, whose hidden form targets `bank.com`; the browser includes the cookies and the server obeys.
- Defenses: `SameSite` cookies (`Lax` or `Strict`; modern browsers default to Lax-like behavior, but don't rely on it), CSRF tokens, checking `Origin`, and never changing state on GET.
- APIs using an `Authorization` header aren't vulnerable the same way. CORS does not prevent CSRF by itself.

## Example
```js
res.cookie('sid', sessionId, {
  httpOnly: true, secure: true, sameSite: 'lax',
});
// plus: verify a CSRF token on POST/PUT/PATCH/DELETE
```
- `sameSite` blocks the cookie on most cross-site POSTs; the token is a second layer attackers can't forge.

## Watch Out
- Impact: unwanted password or email changes, transfers or deletions under the victim's session.
- Don't assume CORS or browser defaults protect you.

## Key Takeaways
- Browsers send cookies even for requests another site triggers.
- Use SameSite cookies plus CSRF tokens.
- Never change state on GET.

## Remember
Cookies are sent automatically, so make sure the user actually meant the request.
