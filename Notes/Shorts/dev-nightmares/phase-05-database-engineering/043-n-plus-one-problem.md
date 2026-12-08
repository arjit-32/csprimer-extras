# One API Request Created 1,000 Queries

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#43)
- **Why it matters:** N+1 turns one list endpoint into hundreds of round trips that work fine in dev and crush production.

## Overview
Fetching a list (1 query) and then querying related data for each item (N queries) gives N+1 queries. Each is fast, but the round trips add up.

## Diagram
```text
 N+1:   SELECT posts             -> 1 query
        SELECT user (post 1)     -> +1
        ...                         (100 posts)
        SELECT user (post 100)   -> +1      = 101 queries
 Fixed: SELECT posts, then SELECT users WHERE id = ANY(...)
                                            = 2 queries
```
*Round trips, not query speed, make the loop expensive.*

## How It Works
- 100 posts with one author query each means 101 queries.
- Fix it with a JOIN, or a second query using `WHERE id = ANY(...)` and grouping in code.
- ORMs offer eager loading for the same purpose.

## Example
```js
// N+1: one query per post
for (const p of posts)
  p.author = await db.query('SELECT * FROM users WHERE id=$1', [p.author_id]);

// 2 queries total
const users = await db.query('SELECT * FROM users WHERE id = ANY($1)',
                             [posts.map(p => p.author_id)]);
```
- Then map users by id in code.

## Watch Out
- Endpoints slow down as list size grows, and pool connections go to trivial queries.
- It looks fine in dev with small data.

## Key Takeaways
- A query inside a loop is an N+1.
- Fetch related rows in bulk: JOIN, or `= ANY(...)`.
- Round trips cost more than the queries themselves.

## Remember
Never query inside a loop; fetch related data in bulk.
