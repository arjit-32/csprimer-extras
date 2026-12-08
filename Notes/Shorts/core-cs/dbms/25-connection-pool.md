# Connection Pool — Why Doesn't Your App Open a DB Connection Every Time?

- **Series:** Core CS → DBMS (#25)
- **Why it matters:** Understand backend database performance.

## Overview
A connection pool keeps a set of open database connections that your app reuses. Opening one is expensive: TCP handshake, TLS, authentication, and session setup (PostgreSQL forks a process per connection). Databases also cap connections (PostgreSQL's `max_connections` defaults to 100).

## Diagram
```text
 requests            POOL (max 10)                 DATABASE
+-------+          +----------------+            +----------+
| req 1 |--borrow->| conn A (busy)  |===========>|          |
| req 2 |--borrow->| conn B (busy)  |===========>| max_conn |
| req 3 |          | conn C (idle)  |            |  = 100   |
| req 11|--wait--> | ...            |            +----------+
+-------+  queue   +----------------+
      release: connection goes back to the pool
```
*Requests borrow open connections and release them; extras wait in a queue.*

## How It Works
- At startup (or lazily) the pool opens a few connections and keeps them.
- A request borrows a connection, runs its queries, and releases it back.
- If all are busy, new requests wait in a queue until one frees up or a timeout hits.
- Pool size bounds the load on the database; bigger is not always better.
- Leaks (borrowing without releasing) eventually exhaust the pool, so requests hang.

## Example
```js
const pool = new Pool({ max: 10 });          // pg default max is 10
app.get('/u/:id', async (req, res) => {
  const { rows } = await pool.query('SELECT * FROM users WHERE id=$1', [req.params.id]);
  res.json(rows[0]);
});
```
Create one pool at startup; `pool.query` borrows and releases automatically. With `pool.connect()`, always release in `finally`.

## Watch Out
- Not a thread pool (reuses workers) or HTTP keep-alive (reuses a client-server HTTP connection). External poolers like PgBouncer pool across many app instances.
- App instances times pool size can exceed the database's limit; "too many connections" and hanging requests are common production errors.

## Remember
Reuse connections: open once, borrow, release, and size the pool carefully.

## Script Overview
- **Hook:** "Opening a database connection per request will hurt you."
  - Show: Face-to-camera, then a stopwatch text overlay on 'connect'.
- **Point 1:** "Connecting costs a handshake, TLS, auth and session setup."
  - Show: Text overlay: the four steps as a short list.
- **Point 2:** "A pool keeps connections open. Requests borrow and release them."
  - Show: Diagram: trace borrow, use, release.
- **Point 3:** "Too many instances times pool size exceeds limits, and leaks hang requests."
  - Show: Diagram: the queue and the max_conn box.
- **Example:** "One pg Pool at startup; pool.query borrows and releases for you."
  - Show: JS block from the Example in the editor.
- **Takeaway:** "Open once, borrow, release, and size the pool carefully."
  - Show: Face-to-camera with the Remember line as text overlay.
