# CORS Worked Locally but Failed in Production

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#28)
- **Why it matters:** CORS errors come from browser rules about cross-origin requests, and the fix is on the server's response headers.

## Overview
CORS is enforced by the browser, not the server. A page on one origin calling an API on another only works if the API sends matching headers.

## Diagram
```text
 Page: https://app.example.com        API: https://api.example.com

 Browser --> OPTIONS /data   (preflight)
         <-- Access-Control-Allow-Origin: https://app.example.com
             Access-Control-Allow-Credentials: true
 Browser --> POST /data      (only sent if the preflight passed)

 curl / Postman / server-to-server: no CORS check at all
```
*The browser enforces CORS; the server only supplies the headers.*

## How It Works
- The browser requires `Access-Control-Allow-Origin` to match the page's origin.
- Non-simple requests trigger a preflight `OPTIONS` request first.
- With credentials, `*` isn't allowed; you must name the exact origin.
- curl and server-to-server calls ignore CORS entirely.

## Example
```js
const cors = require("cors");
app.use(cors({
  origin: "https://app.example.com",
  credentials: true,
}));   // register before auth and routes so preflights succeed
```
- Locally a dev proxy or same origin hides the issue; in production the frontend's origin differs.

## Watch Out
- Frontend calls fail in the browser while Postman works.
- Setting `origin: "*"` or reflecting any origin with credentials weakens protection. CORS is not API security.

## Key Takeaways
- CORS is a browser rule; the server only sends headers.
- Allow the exact origins you trust.
- Do not treat CORS as API security.

## Remember
CORS is a browser rule, so allow the exact origins you trust and don't treat it as API security.
