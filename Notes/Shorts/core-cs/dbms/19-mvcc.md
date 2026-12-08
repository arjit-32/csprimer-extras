# MVCC — How Do Databases Let Reads and Writes Coexist?

- **Series:** Core CS → DBMS (#19)
- **Why it matters:** Understand modern database concurrency.

## Overview
Multi-Version Concurrency Control keeps multiple versions of a row. Readers see a consistent snapshot from an older version while writers create a new one, so readers don't block writers and writers don't block readers.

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
- Each transaction (or statement, at Read Committed) gets a snapshot of what was committed when it began.
- An UPDATE creates a new row version and supersedes the old one.
- A reader picks the version visible to its snapshot, so it never waits for the writer.
- Two writers on the same row still conflict: the second waits or fails.

## Example
- A 30-second analytics query runs while checkouts keep updating orders.
- The analytics query sees a frozen snapshot, and checkouts aren't blocked.

## Watch Out
- Old versions are cleaned up later (PostgreSQL `VACUUM`, InnoDB purge). Idle-in-transaction connections keep them alive and cause bloat.
- MVCC handles read-write conflicts. Locks still handle write-write conflicts.

## Key Takeaways
- MVCC keeps multiple row versions.
- Readers use snapshots, so reads and writes don't block each other.
- Close transactions promptly so cleanup can run.

## Remember
MVCC keeps many row versions, so readers read the past while writers write the future.
