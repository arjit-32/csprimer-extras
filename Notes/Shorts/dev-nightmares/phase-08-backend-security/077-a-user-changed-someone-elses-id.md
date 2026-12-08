# A User Changed Someone Else's ID

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#77)
- **Why it matters:** IDOR / broken access control is consistently at the top of web security risk lists and is easy to introduce.

## Overview
An Insecure Direct Object Reference (IDOR) lets a user change an id in a request and reach someone else's data. Broken access control sits near the top of web security risk lists and is easy to introduce.

## How It Works
- The endpoint takes an id from the request (`/orders/1042`) and fetches it without checking ownership.
- The attacker changes `1042` to `1043` and reads another user's order.
- UUIDs only make guessing harder; they are not access control.
- Fix: a server-side ownership check on every read and write, ideally inside the query.

## Example
```js
// vulnerable
db.query('SELECT * FROM orders WHERE id = $1', [req.params.id]);

// safe: scope by the authenticated user
db.query('SELECT * FROM orders WHERE id = $1 AND user_id = $2',
  [req.params.id, req.user.id]);
```
- Someone else's order is simply not found; return 404 so it doesn't confirm the order exists.

## Watch Out
- Iterating ids gives mass data exposure; the same flaw on PUT/DELETE allows unauthorized changes.
- Check ownership on writes as well as reads.

## Key Takeaways
- An id from the client is untrusted input.
- Scope every query by the authenticated user.
- Hidden or random ids are not a substitute.

## Remember
Never trust an id from the client; check ownership on the server, every time.
