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
- `express-session` uses an in-memory store by default, which loses sessions on restart, fails across instances, and isn't meant for production.
- A shared store (Redis) lets every instance and restart see the same sessions.
- `secure: true` only works over HTTPS, so behind a TLS-terminating proxy you need `trust proxy`.
- `httpOnly`, `sameSite`, and `maxAge` control JS access, cross-site sends, and expiry.

## Example
```js
app.set("trust proxy", 1);
app.use(session({
  store: redisStore, secret: process.env.SESSION_SECRET,
  resave: false, saveUninitialized: false,
  cookie: { secure: true, httpOnly: true, sameSite: "lax", maxAge: 86400000 },
}));
```

## Watch Out
- Users logged out after each deploy, or bounced between instances behind a load balancer.
- Users never logged in because the secure cookie was dropped.

## Key Takeaways
- The default memory store is for development only.
- Use a shared store such as Redis.
- Set `trust proxy` and cookie flags deliberately.

## Remember
Use a shared session store and set cookie flags and `trust proxy` deliberately.
