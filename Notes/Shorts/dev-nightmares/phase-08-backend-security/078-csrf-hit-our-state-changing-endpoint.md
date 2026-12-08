# CSRF Hit Our State-Changing Endpoint

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#78)
- **Why it matters:** Browsers attach cookies automatically, so another site can trigger actions as your logged-in user.

## Overview
Cross-Site Request Forgery abuses cookie authentication: browsers attach cookies automatically, so another site can trigger actions as your logged-in user.

## Diagram
```text
1. user logs in at bank.com  --> browser stores cookie sid=...
2. user opens evil.com (hidden form: POST bank.com/transfer)

 evil.com page --auto-submit--> bank.com/transfer
                                   ^
        browser attaches the bank.com cookie by itself
 bank.com sees a valid session and obeys
 defenses: SameSite cookie, CSRF token, Origin check
```
*The forged request looks valid because the browser adds the cookie.*

## How It Works
- Misconception: a valid session cookie means the user meant to send the request.
- A logged-in `bank.com` user visits `evil.com`, whose hidden form or request targets `bank.com`; the browser includes bank.com's cookies and the server obeys.
- Defenses: `SameSite` cookies (`Lax` or `Strict`; modern browsers default to Lax-like behavior but don't rely on that alone), CSRF tokens, checking `Origin`/`Referer`, and never changing state on GET.
- APIs using an `Authorization` header instead of cookies aren't vulnerable the same way, since browsers don't attach it automatically.
- CORS does not prevent CSRF by itself.

## Example
```js
res.cookie('sid', sessionId, {
  httpOnly: true,
  secure: true,
  sameSite: 'lax',
});
// plus: verify a CSRF token on POST/PUT/PATCH/DELETE
```
`sameSite: 'lax'` stops the cookie on most cross-site POSTs; `httpOnly` hides it from JS, `secure` limits it to HTTPS; the token check is a second layer attackers can't forge.

## Watch Out
- Impact: unwanted password or email changes, transfers or deletions under the victim's session.
- Don't assume CORS or browser defaults protect you.

## Remember
Cookies are sent automatically, so make sure the user actually meant the request.

## Script Overview
- **Hook:** "A different website can make your logged-in user transfer money."
  - Show: Face-to-camera, then a text overlay: "evil.com -> bank.com".
- **Point 1:** "evil.com sends a request to bank.com, and the browser attaches the cookie."
  - Show: The Diagram: the auto-submit arrow with the cookie note highlighted.
- **Point 2:** "The server sees a valid session and obeys."
  - Show: Diagram: highlight the "bank.com sees a valid session" line.
- **Point 3:** "Fix it with SameSite cookies and CSRF tokens, and never change state on GET."
  - Show: Diagram: highlight the defenses line.
- **Example:** "A session cookie set with `sameSite: 'lax'`, plus a token check."
  - Show: The code block in Example; highlight `sameSite`, `httpOnly` and `secure`.
- **Takeaway:** "Cookies prove who sent it, not that they meant it."
  - Show: Face-to-camera with the Remember line as a text overlay.
