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
- **Misconception:** LIMIT and OFFSET is the standard way to paginate and it scales.
- **Reality:** `OFFSET 100000` makes the database walk past 100,000 rows and discard them.
- If rows are inserted or deleted between page requests, items shift, causing duplicates or missed rows.
- A cursor remembers the last seen value and uses an indexed WHERE to start right after it; the client sends the last id back for the next page.

## Example
```sql
-- Slow deep page
SELECT * FROM posts ORDER BY id LIMIT 20 OFFSET 100000;

-- Cursor: jump straight to where the last page ended
SELECT * FROM posts WHERE id > 100020 ORDER BY id LIMIT 20;
```
OFFSET reads and discards 100,000 rows; the cursor query uses the index to start after id 100020.

## Watch Out
- For non-unique sort columns, include a unique tiebreaker such as (created_at, id).
- Symptoms are slow deep pages, duplicates in infinite scroll feeds, and slow scrapers or exports.

## Remember
For large or changing data, paginate by cursor, not by offset.

## Script Overview
- **Hook:** "Page 5,000 took forever to load. Page 1 was instant."
  - Show: Overlay of two timers: 5ms and 4s.
- **Point 1:** "OFFSET reads and throws away every skipped row."
  - Show: Diagram: the OFFSET line.
- **Point 2:** "Changing data makes pages skip or repeat items."
  - Show: Text overlay: 'insert while paging = duplicates'.
- **Point 3:** "A cursor uses an indexed WHERE after the last seen value."
  - Show: Diagram: the cursor line.
- **Example:** "OFFSET 100000 versus WHERE id > 100020."
  - Show: The two SQL queries from the Example block.
- **Takeaway:** "For big or changing data, paginate by cursor."
  - Show: Remember line as text overlay.
