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
- **Misconception:** Looping and fetching related data per item is fine, each query is fast.
- **Reality:** 100 posts with one author query each means 101 queries.
- Fix it with a JOIN, or a second query using `WHERE id = ANY(...)` and grouping in code.
- ORMs offer eager loading for the same purpose.

## Example
```js
// N+1: 1 query + one per post
const posts = await db.query('SELECT * FROM posts LIMIT 100');
for (const p of posts) p.author = await db.query('SELECT * FROM users WHERE id=$1', [p.author_id]);

// 2 queries total
const users = await db.query('SELECT * FROM users WHERE id = ANY($1)', [posts.map(p => p.author_id)]);
```
The fix collects all author ids and fetches them in one query; then map users by id in code.

## Watch Out
- Endpoints get slower as list size grows.
- Pool connections are wasted on trivial queries.
- It works fine in dev with small data.

## Remember
Never query inside a loop; fetch related data in bulk.

## Script Overview
- **Hook:** "One API request quietly fired a thousand queries."
  - Show: Terminal log scrolling with repeated SELECT lines.
- **Point 1:** "One query for the list, then one more per item."
  - Show: Diagram: the N+1 lines.
- **Point 2:** "Each query is fast, but the round trips add up."
  - Show: Text overlay: '101 round trips'.
- **Point 3:** "Fetch in bulk with a JOIN or ANY(...), or use eager loading."
  - Show: Diagram: the fixed two-query line.
- **Example:** "101 author queries versus two in total."
  - Show: The Example code block, loop versus ANY query.
- **Takeaway:** "Never query inside a loop."
  - Show: Remember line as text overlay.
