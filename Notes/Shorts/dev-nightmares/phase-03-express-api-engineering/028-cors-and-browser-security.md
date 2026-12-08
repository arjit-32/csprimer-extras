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
- **Misconception:** CORS is a server-side security feature that blocks bad clients.
- **Reality:** the browser requires `Access-Control-Allow-Origin` to match the page's origin.
- Non-simple requests trigger a preflight `OPTIONS` request first.
- With credentials, `*` isn't allowed; you must name the exact origin.
- curl and server-to-server calls ignore CORS entirely.

## Example
```js
const cors = require("cors");
app.use(cors({
  origin: "https://app.example.com",
  credentials: true,
}));
```
Locally a dev proxy or `localhost` origin hides the issue; in production the frontend's origin differs. Register CORS before auth and routes so preflights succeed.

## Watch Out
- Frontend calls fail in the browser while Postman works.
- Teams set `origin: "*"` or reflect any origin with credentials, which weakens protection.
- CORS is not API security.

## Remember
CORS is a browser rule, so allow the exact origins you trust and don't treat it as API security.

## Script Overview
- **Hook:** "It works in Postman, but the browser blocks it. Is your server broken?"
  - Show: Browser console showing a red CORS error next to a working Postman call.
- **Point 1:** "CORS is a browser rule; curl and server calls ignore it completely."
  - Show: Text overlay: browser checks, curl does not.
- **Point 2:** "Non-simple requests send a preflight `OPTIONS` request first."
  - Show: The Diagram, preflight and POST lines.
- **Point 3:** "With credentials the origin must be exact, never a star."
  - Show: Code: the `cors({ origin, credentials })` call.
- **Example:** "Allow your frontend's exact origin, registered before auth and routes."
  - Show: The Example code block in an editor.
- **Takeaway:** "CORS is a browser rule, so allow trusted origins and don't treat it as security."
  - Show: Face-to-camera with the Remember line as text.
