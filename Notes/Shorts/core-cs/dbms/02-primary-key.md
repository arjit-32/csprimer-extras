# Primary Key — How Does a Database Identify a Row?

- **Series:** Core CS → DBMS (#2)
- **Why it matters:** Understand unique row identification.

## Overview
A primary key (PK) is a column (or set of columns) whose value uniquely identifies each row. It cannot be `NULL` and cannot repeat. Without one, you cannot reliably update, delete or reference a specific row, because names and emails can collide or change.

## How It Works
- The database enforces uniqueness and non-null on every insert and update.
- It automatically builds a unique index on the PK, so lookups by PK are fast.
- Other tables reference it through foreign keys.
- Common choices: auto-increment integer (`SERIAL`, `AUTO_INCREMENT`) or UUID.
- A natural key (like email) comes from real data. A surrogate key (like an id) is generated and meaningless.

## Example
`GET /users/:id` runs `SELECT * FROM users WHERE id = $1` and finds exactly one row through the PK index.

```sql
CREATE TABLE users (
  id SERIAL PRIMARY KEY,
  email TEXT UNIQUE NOT NULL
);
```

## Watch Out
- A table has one PK and it can't be NULL. It can have many `UNIQUE` columns, and in most databases those can hold NULLs (how many varies by engine).
- Email as a PK is risky: people change email, and every referencing row would need updating.
- Sequential ids in URLs are guessable. UUIDs avoid that, at the cost of larger indexes.

## Remember
A primary key is a row's permanent, unique, non-null identity.

## Script Overview
- **Hook:** "How does a database know which exact row you mean?"
  - Show: face-to-camera, two users named Asha on screen
- **Point 1:** "A primary key is unique and never NULL, enforced on every write."
  - Show: text overlay: UNIQUE + NOT NULL, then a failed duplicate insert in the terminal
- **Point 2:** "It gets a unique index automatically, so lookups by key are fast."
  - Show: the CREATE TABLE code block, PRIMARY KEY highlighted
- **Point 3:** "Prefer a generated id over email, because emails change."
  - Show: two-column comparison text: natural key vs surrogate key
- **Example:** "GET /users/:id finds exactly one row through the PK index."
  - Show: the SELECT ... WHERE id = $1 query with one result row
- **Takeaway:** "A primary key is a row's permanent, unique, non-null identity."
  - Show: text overlay of the Remember line
