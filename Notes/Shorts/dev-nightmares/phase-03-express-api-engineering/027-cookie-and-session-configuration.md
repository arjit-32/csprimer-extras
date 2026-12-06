# Users Were Randomly Logged Out

- **Series:** Dev Nightmares → Phase 3 — Express.js & API Engineering (#27)
- **Why it matters:** Wrong session storage or cookie flags cause sessions to vanish on restarts, across instances, or behind proxies.

## Overview
Login that works locally can break in production because of session storage and cookie settings. Sessions vanish on restarts, across instances, or behind proxies.

## Diagram
```text
 Browser --HTTPS--> TLS proxy / LB --HTTP--> Instance A
                                         \--HTTP--> Instance B

 default memory store : A has session, B does not  --> logged out
 restart / deploy     : memory wiped               --> logged out
 secure cookie, no trust proxy : cookie dropped    --> never logged in

 fix: shared store (Redis) + trust proxy + deliberate cookie flags
```
*Each failure comes from a gap between local and production setup.*

## How It Works
- **Misconception:** if login works locally, sessions will work in production.
- **Reality:** `express-session` uses an in-memory store by default, which loses sessions on restart, fails across multiple instances, and isn't meant for production.
- A shared store (Redis) lets every instance and restart see the same sessions.
- `secure: true` only sets the cookie over HTTPS, so behind a TLS-terminating proxy you need `trust proxy`.
- `httpOnly`, `sameSite`, and `maxAge` control JS access, cross-site sends, and expiry.

## Example
```js
app.set("trust proxy", 1);
app.use(session({
  store: redisStore,
  secret: process.env.SESSION_SECRET,
  resave: false,
  saveUninitialized: false,
  cookie: { secure: true, httpOnly: true, sameSite: "lax", maxAge: 86400000 },
}));
```
A shared store plus deliberate cookie flags and `trust proxy`.

## Watch Out
- Users logged out after each deploy.
- Users randomly bounced between instances behind a load balancer.
- Users never logged in because the secure cookie was dropped.

## Remember
Use a shared session store and set cookie flags and `trust proxy` deliberately.

## Script Overview
- **Hook:** "Login works on your laptop. In production, users get logged out randomly."
  - Show: Face-to-camera, then the Diagram.
- **Point 1:** "The default session store is memory, lost on restart and per instance."
  - Show: The Diagram, first two failure lines.
- **Point 2:** "A shared store like Redis gives every instance the same sessions."
  - Show: The Diagram, fix line, and the `store: redisStore` code.
- **Point 3:** "`secure` cookies behind a TLS proxy need `trust proxy` set."
  - Show: Code: `app.set("trust proxy", 1)` highlighted.
- **Example:** "One session config sets the store, the cookie flags and the proxy."
  - Show: The Example code block, flags annotated.
- **Takeaway:** "Use a shared session store, and set cookie flags and `trust proxy` deliberately."
  - Show: Face-to-camera with the Remember line as text.
