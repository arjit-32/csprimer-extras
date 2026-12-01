# Table Design & Constraints

## 1. Constraints
| Constraint | Guarantees |
|---|---|
| `PRIMARY KEY` | unique, not null; one per table (row identity) |
| `NOT NULL` | value required |
| `UNIQUE` | no duplicates (NULLs allowed, many) |
| `DEFAULT` | value used when omitted |
| `CHECK (expr)` | row must satisfy the rule |
| `FOREIGN KEY` | see next topic |

```sql
CREATE TABLE accounts (
  id      INT AUTO_INCREMENT PRIMARY KEY,
  email   VARCHAR(100) NOT NULL UNIQUE,
  balance DECIMAL(10,2) NOT NULL DEFAULT 0,
  CONSTRAINT chk_balance CHECK (balance >= 0)
) ENGINE=InnoDB;
```

## 2. Design rules
- Every table gets a primary key (surrogate `AUTO_INCREMENT` id is the usual choice).
- One fact in one place (normalize to ~3NF), then denormalize only for measured needs.
- Enforce rules in the database, not only in app code.

## 3. Changing a table
```sql
ALTER TABLE accounts ADD COLUMN created_at DATETIME DEFAULT CURRENT_TIMESTAMP;
ALTER TABLE accounts RENAME TO members;
```

## Gotchas
- `CHECK` is enforced only from 8.0.16; older versions parse and ignore it.
- `UNIQUE` / primary key already create an index: don't add another on the same column.
- `ALTER TABLE` on a huge table can lock/rebuild it: plan migrations.
