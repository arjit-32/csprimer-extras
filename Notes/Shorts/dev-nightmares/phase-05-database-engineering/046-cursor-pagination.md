# OFFSET Pagination Destroyed Performance

- **Series:** Dev Nightmares → Phase 5 — Database Engineering (#46)
- **Why it matters:** Deep OFFSET pages get slower and can skip or repeat rows when data changes.

## Overview
LIMIT/OFFSET looks like the standard way to paginate, but deep pages get slower and results shift when data changes. Cursor (keyset) pagination avoids both.

## Diagram
```text
 OFFSET 100000:
   [ 100,000 rows read and thrown away ][ 20 rows returned ]
 Cursor (WHERE id > 100020):
   index jumps straight to ------------> [ 20 rows returned ]
```
*OFFSET pays for every skipped row; a cursor starts right after the last one.*

## How It Works
- `OFFSET 100000` makes the database walk past 100,000 rows and discard them.
- If rows are inserted or deleted between requests, items shift, causing duplicates or misses.
- A cursor remembers the last seen value and uses an indexed WHERE to start right after it.

## Example
```sql
-- Slow deep page
SELECT * FROM posts ORDER BY id LIMIT 20 OFFSET 100000;

-- Cursor: client sends back the last id it saw
SELECT * FROM posts WHERE id > 100020 ORDER BY id LIMIT 20;
```

## Watch Out
- For non-unique sort columns, add a unique tiebreaker such as (created_at, id).
- Symptoms: slow deep pages, duplicates in infinite scroll, slow exports.

## Key Takeaways
- OFFSET cost grows with page depth.
- Cursors stay fast and stable as data changes.
- Sort on an indexed, unique key.

## Remember
For large or changing data, paginate by cursor, not by offset.
