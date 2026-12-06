# A User Changed Someone Else's ID

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#77)
- **Why it matters:** IDOR / broken access control is consistently at the top of web security risk lists and is easy to introduce.

## Overview
An Insecure Direct Object Reference (IDOR) lets a user change an id in a request and reach someone else's data. Broken access control is consistently near the top of web security risk lists and is easy to introduce.

## How It Works
- Misconception: users only see their own data because the UI only shows their own links.
- The endpoint takes an id from the request (`/orders/1042`) and fetches it without checking ownership.
- The attacker changes `1042` to `1043` and reads another user's order.
- UUIDs or hidden ids only make guessing harder; they are not access control.
- Fix: a server-side ownership check on every access, ideally inside the query so unauthorized rows can't be returned.

## Example
```js
// vulnerable
const order = await db.query('SELECT * FROM orders WHERE id = $1', [req.params.id]);

// safe: scope by the authenticated user
const order = await db.query(
  'SELECT * FROM orders WHERE id = $1 AND user_id = $2',
  [req.params.id, req.user.id]
);
if (!order.rows[0]) return res.sendStatus(404);
```
The safe query also requires the logged-in user's id; someone else's order is simply not found (404 avoids confirming it exists).

## Watch Out
- Iterating ids gives mass data exposure; the same flaw on PUT/DELETE allows unauthorized changes.
- Check ownership on writes as well as reads.

## Remember
Never trust an id from the client; check ownership on the server, every time.

## Script Overview
- **Hook:** "Change one number in the URL and you can read someone else's order."
  - Show: Browser address bar changing `/orders/1042` to `/orders/1043`.
- **Point 1:** "The server fetched by id and never asked whose it was; that's an IDOR."
  - Show: Code editor showing the unscoped query.
- **Point 2:** "Add `AND user_id = ...` so the query only returns your own rows."
  - Show: Code editor showing the scoped query with the added clause highlighted.
- **Point 3:** "UUIDs don't fix it; they only hide the number."
  - Show: Text overlay: "Hard to guess != access control".
- **Example:** "An unscoped order query next to one scoped by user."
  - Show: The code block in Example, vulnerable and safe versions side by side.
- **Takeaway:** "Logged in isn't enough; check ownership on every request."
  - Show: Face-to-camera with the Remember line as a text overlay.
