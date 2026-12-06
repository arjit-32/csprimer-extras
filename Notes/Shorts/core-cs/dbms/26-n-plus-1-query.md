# N+1 Query — How Did One Query Become 101?

- **Series:** Core CS → DBMS (#26)
- **Why it matters:** Spot and fix the hidden performance bug where loading a list triggers one extra query per item.

## Overview
The N+1 problem: one query fetches N parent rows, then one more query per parent fetches related data, so N+1 queries total. It usually comes from code (or an ORM's lazy loading) hiding queries inside a loop. Each query is fast, but N round trips add up.

## Diagram
```text
N+1 (101 round trips)              Fixed (1 round trip)
App            DB                  App            DB
 |--posts------>|                   |--JOIN-------->|
 |<-100 rows----|                   |<-100 rows+name|
 |--user 1----->|
 |<-------------|
 |--user 2----->|
 |<-------------|
 |   ... x 100  |
```
*A loop sends one query per row; a JOIN fetches everything in a single trip.*

## How It Works
- Query 1: `SELECT * FROM posts LIMIT 100`.
- For each of the 100 posts, code runs `SELECT * FROM users WHERE id = ?`: 101 queries total.
- Each query pays round-trip latency and uses a connection and database work.
- It looks fine in development with 5 rows and falls over in production with thousands.
- Fix: a **JOIN**, batching with `WHERE id IN (...)` (2 queries), ORM eager loading (`include`, `select_related`), or a DataLoader in GraphQL.

## Example
```js
// N+1: 1 + N queries
const posts = (await pool.query('SELECT * FROM posts LIMIT 100')).rows;
for (const p of posts)
  p.author = (await pool.query('SELECT * FROM users WHERE id=$1', [p.user_id])).rows[0];

// Fixed: 1 query
const { rows } = await pool.query(
  'SELECT p.*, u.name FROM posts p JOIN users u ON u.id = p.user_id LIMIT 100');
```

## Watch Out
- Not a slow query: every individual query is fast and indexed, so a single-query profiler will not flag it. Check query counts per request.
- It is one of the most common causes of slow endpoints in apps using ORMs.

## Remember
If you query inside a loop, you probably have N+1, so join or batch instead.

## Script Overview
- **Hook:** "One endpoint, 101 database queries. Nobody noticed."
  - Show: Face-to-camera, then a terminal log scrolling 101 queries.
- **Point 1:** "One query for the list, then one more per row."
  - Show: Diagram: left side, the repeated user requests.
- **Point 2:** "Each query is fast, but the round trips add up in production."
  - Show: Text overlay: 5 rows in dev vs thousands in prod.
- **Point 3:** "Fix it with a JOIN, an IN batch, or ORM eager loading."
  - Show: Diagram: right side, the single JOIN trip.
- **Example:** "A loop querying users per post versus one JOIN query."
  - Show: Both code blocks from the Example, side by side.
- **Takeaway:** "A query inside a loop means N+1, so join or batch instead."
  - Show: Face-to-camera with the Remember line as text overlay.
