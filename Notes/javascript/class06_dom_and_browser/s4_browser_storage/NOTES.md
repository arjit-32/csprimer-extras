# Browser Storage

## 1. localStorage / sessionStorage
- Key-value, **strings only**. Same API for both.
- `localStorage`: survives browser restart, shared by all tabs of the same origin.
- `sessionStorage`: one tab only, cleared when the tab closes.

```js
localStorage.setItem("user", JSON.stringify({ name: "Ann" }));
const user = JSON.parse(localStorage.getItem("user"));   // null if missing
localStorage.removeItem("user");
localStorage.clear();
```

## 2. Cookies
- Server sets them via `Set-Cookie`; browser sends them back on **every** request to that domain.
- Used for sessions/auth. Small (~4KB).

```
Set-Cookie: id=42; Max-Age=3600; Path=/; Secure; HttpOnly; SameSite=Strict
```
| Flag | Effect |
|---|---|
| `HttpOnly` | invisible to JS (blocks XSS theft); only the server can set it |
| `Secure` | HTTPS only |
| `SameSite` | limits cross-site sending (CSRF) |

```js
document.cookie = "theme=dark; max-age=3600; path=/";   // client-side set (adds one cookie)
```

## 3. Comparison
| | localStorage | sessionStorage | Cookies |
|---|---|---|---|
| Lifetime | until cleared | until tab closes | `Expires`/`Max-Age` |
| Size | ~5MB | ~5MB | ~4KB |
| Sent to server | no | no | yes |
| Scope | origin, all tabs | origin, one tab | domain + path |

## 4. Gotchas
- `JSON.parse(null)` returns `null`; `getItem` on a missing key returns `null`, not `undefined`.
- Never store secrets/tokens in `localStorage` (any XSS can read it).
- Synchronous API, so don't store huge data; use **IndexedDB** for large/structured data.
- Prefer `Max-Age` over a hard-coded `Expires` date (a fixed date can already be in the past).
- Some browsers ignore cookies on `file://` pages; use a local server if the cookie line is empty.

Open in browser: double-click `BrowserStorageDemo.html`, then reload it and open a second tab.
