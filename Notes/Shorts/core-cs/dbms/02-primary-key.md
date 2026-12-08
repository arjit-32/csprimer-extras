# Primary Key — How Does a Database Identify a Row?

- **Series:** Core CS → DBMS (#2)
- **Why it matters:** Understand unique row identification.

## Overview
A primary key (PK) is a column, or set of columns, whose value uniquely identifies each row. It cannot be `NULL` and cannot repeat. Without one, you cannot reliably update, delete or reference a specific row, because names and emails collide or change.

## How It Works
- The database enforces uniqueness and non-null on every insert and update.
- It builds a unique index on the PK automatically, so lookups by PK are fast.
- Other tables reference it through foreign keys.
- A natural key (email) comes from real data. A surrogate key (`SERIAL`, `AUTO_INCREMENT` id, or UUID) is generated and meaningless.

## Example
`GET /users/:id` runs `SELECT * FROM users WHERE id = $1` and finds exactly one row through the PK index.

```sql
CREATE TABLE users (
  id SERIAL PRIMARY KEY,
  email TEXT UNIQUE NOT NULL
);
```

## Watch Out
- A table has one PK but can have many `UNIQUE` columns. Most databases let `UNIQUE` columns hold NULLs (how many varies by engine).
- Email as a PK is risky: people change email, and every referencing row would need updating.

## Key Takeaways
- A PK is unique, non-null and identifies exactly one row.
- Prefer a generated surrogate id over data that can change.
- The PK index makes lookups by id fast.

## Remember
A primary key is a row's permanent, unique, non-null identity.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IBM: what is a primary key (explainer with customers and orders example)](https://www.ibm.com/think/topics/primary-key) · credit: IBM
- [Red Gate: what is a primary key (includes composite key example)](https://www.red-gate.com/blog/what-is-primary-key/) · credit: Red Gate
