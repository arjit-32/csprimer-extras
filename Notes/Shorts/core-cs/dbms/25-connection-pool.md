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
- The pool opens a few connections and keeps them.
- A request borrows one, runs its queries, and releases it.
- If all are busy, requests queue until one frees up or a timeout hits.
- Leaks (borrowing without releasing) eventually exhaust the pool and requests hang.

## Example
```js
const pool = new Pool({ max: 10 });   // pg default max is 10
const { rows } = await pool.query('SELECT * FROM users WHERE id=$1', [id]);
```
Create one pool at startup. `pool.query` borrows and releases automatically. With `pool.connect()`, release in `finally`.

## Watch Out
- App instances times pool size can exceed the database limit, giving "too many connections". External poolers like PgBouncer help.
- Bigger pools are not always faster: pool size bounds load on the database.

## Key Takeaways
- Reuse connections instead of opening one per request.
- Always release what you borrow.
- Size the pool against the database's limit.

## Remember
Reuse connections: open once, borrow, release, and size the pool carefully.
