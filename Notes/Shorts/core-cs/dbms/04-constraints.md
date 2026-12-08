# Constraints — Let the Database Protect Your Data

- **Series:** Core CS → DBMS (#4)
- **Why it matters:** Understand data integrity.

## Overview
Constraints are rules declared on a table that the database enforces on every write. Application validation can be bypassed by another service, a script, a manual fix, or a race between two requests. Constraints cannot.

## How It Works
- `NOT NULL`: value required. `UNIQUE`: no duplicates.
- `PRIMARY KEY` and `FOREIGN KEY`: identity and references.
- `CHECK`: any row-level condition, e.g. `price >= 0` (MySQL enforces CHECK from 8.0.16).
- A violating `INSERT`/`UPDATE` fails with an error and the data never lands. `DEFAULT` only supplies a value.

## Example
Two simultaneous signups with the same email both pass an app-level "does it exist?" check. The `UNIQUE` constraint lets one insert succeed and rejects the other. Catch the error (PostgreSQL code `23505`) and return 409.

```sql
CREATE TABLE products (
  id SERIAL PRIMARY KEY,
  sku TEXT UNIQUE NOT NULL,
  price NUMERIC CHECK (price >= 0)
);
```

## Watch Out
- App validation gives friendly errors but only protects paths that go through it. Use both.
- "Check then insert" in code has a race. Only a `UNIQUE` constraint reliably prevents duplicates.

## Key Takeaways
- Constraints are enforced on every write, from any source.
- They close races that app checks cannot.
- App validation is for UX, constraints are the last line of defense.

## Remember
Validate in the app for users, constrain in the database for truth.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [PostgreSQL manual: constraints (check, not-null, unique, primary and foreign keys)](https://www.postgresql.org/docs/18/ddl-constraints.html) · credit: PostgreSQL Global Development Group
