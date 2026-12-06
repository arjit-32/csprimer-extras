# MVCC — How Do Databases Let Reads and Writes Coexist?

- **Series:** Core CS → DBMS (#19)
- **Why it matters:** Understand modern database concurrency.

## Overview
Multi-Version Concurrency Control keeps multiple versions of a row. Readers see a consistent snapshot from an older version while writers create a new one, so readers do not block writers and writers do not block readers.

## Diagram
```text
 row id=7 in storage
+--------------------+    +--------------------+
| v1: stock=5        |--->| v2: stock=4        |
| visible to old tx  |    | visible to new tx  |
+--------------------+    +--------------------+
        ^                          ^
        |                          |
  Reader (snapshot)          Writer (UPDATE)
  never waits                creates a new version

  old versions removed later: VACUUM / purge
```
*An UPDATE adds a new version, so a reader on an older snapshot keeps reading the old one.*

## How It Works
- Every transaction gets a snapshot: a view of what was committed when it started (or when the statement started, at Read Committed).
- An UPDATE logically creates a new version and marks the old one superseded.
- A reader uses its snapshot to pick the visible version, so it never waits for the writer.
- Two writers on the same row still conflict: the second waits or fails.
- Old versions are cleaned up later (PostgreSQL: `VACUUM`; MySQL InnoDB: purge via undo logs).

## Example
- A 30-second analytics query runs while checkouts keep updating orders.
- The analytics sees a frozen snapshot; checkouts are not blocked.
- Gotcha: a transaction left open (forgot to COMMIT) keeps old versions alive.

## Watch Out
- Locking blocks conflicting access; MVCC avoids blocking reads using old versions. Real databases combine both: MVCC for reads, locks for write-write conflicts.
- Long-running or idle-in-transaction connections delay cleanup and cause table bloat.

## Remember
MVCC keeps many row versions, so readers read the past while writers write the future.

## Script Overview
- **Hook:** "How can a 30-second report run while writes keep flowing?"
  - Show: Face-to-camera, then a stopwatch text overlay '30s report'.
- **Point 1:** "The database keeps multiple versions of each row."
  - Show: Diagram: highlight v1 and v2 boxes.
- **Point 2:** "Readers use a snapshot, so they never wait for writers."
  - Show: Diagram: point at the Reader and Writer labels.
- **Point 3:** "Old versions are cleaned later, and open transactions delay that."
  - Show: Diagram: bottom line, then text overlay 'idle in transaction = bloat'.
- **Example:** "Analytics reads a frozen snapshot while checkouts update orders."
  - Show: Two terminal sessions: long SELECT running, UPDATE finishing instantly.
- **Takeaway:** "Many versions: readers read the past while writers write the future."
  - Show: Face-to-camera with the Remember line as text overlay.
