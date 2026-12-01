# Cookie Security, CSRF and XSS

## 1. The Two Attacks
| | XSS | CSRF |
| :--- | :--- | :--- |
| What | Attacker script runs on **your** site | Another site makes the browser send a request to yours |
| Why it works | Unescaped user input in HTML | Browser attaches cookies automatically |
| Defence | Escape output, CSP, validate input | SameSite, CSRF token, Origin check |

## 2. XSS Defences
- Escape/encode output by context; use framework templating. Avoid `innerHTML` with user data.
- Add a Content-Security-Policy. `HttpOnly` stops cookie theft but **not** actions done by the script.
- XSS defeats every CSRF defence, so fix XSS first.

## 3. CSRF Defences
- `SameSite=Lax` (or `Strict`) on cookies, as a base layer.
- Never change state on `GET`.
- CSRF token on state-changing requests: double-submit (header must equal cookie) or a server-stored synchronizer token.
- Verify the `Origin` header on `POST/PUT/PATCH/DELETE`.

```js
if (req.headers.origin !== APP_ORIGIN || !safeEq(req.headers["x-csrf-token"], cookies.csrf)) return res.sendStatus(403);
```

## 4. Where Credentials Live
| Place | XSS | CSRF |
| :--- | :--- | :--- |
| HttpOnly cookie | Cannot be read | Needs defences above |
| `localStorage` bearer token | Readable by any script | Not auto-sent |
| In-memory token | Harder to steal | Not auto-sent |

Demo: `node CsrfDemo.js`
