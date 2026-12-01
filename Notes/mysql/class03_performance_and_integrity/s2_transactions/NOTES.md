# Transactions & Isolation

## 1. ACID in one line each
Atomic (all or nothing), Consistent (constraints hold), Isolated (concurrent transactions don't see each other's half-work), Durable (committed = survives crash).

## 2. Commands (InnoDB only)
```sql
START TRANSACTION;
UPDATE acct SET balance = balance - 30 WHERE id = 1;
UPDATE acct SET balance = balance + 30 WHERE id = 2;
COMMIT;            -- or ROLLBACK;
```
- `SAVEPOINT s1;` / `ROLLBACK TO SAVEPOINT s1;` undo part of a transaction.
- Default `autocommit = 1`: outside `START TRANSACTION`, every statement is its own transaction.

## 3. Isolation levels
| Level | Dirty read | Non-repeatable read | Phantom |
|---|---|---|---|
| `READ UNCOMMITTED` | yes | yes | yes |
| `READ COMMITTED` | no | yes | yes |
| `REPEATABLE READ` (MySQL default) | no | no | mostly no in InnoDB |
| `SERIALIZABLE` | no | no | no |
```sql
SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;
```
- Without `SESSION`, it applies to the next transaction only.

## 4. Locking reads
- `SELECT ... FOR UPDATE` locks the rows until commit (read-then-write safely).
- `FOR UPDATE SKIP LOCKED` is the work-queue pattern.

## Gotchas
- `FOR UPDATE` in autocommit releases the lock instantly: wrap it in a transaction.
- Keep transactions short; long ones hold locks and bloat undo logs.
- Deadlocks happen: MySQL kills one transaction (error 1213); catch it and retry.
- DDL (`CREATE`/`ALTER`/`DROP`) commits implicitly and cannot be rolled back.
