# Constraints — Let the Database Protect Your Data

- **Series:** Core CS → DBMS (#4)
- **Why it matters:** Understand data integrity.

## Overview
Constraints are rules declared on a table that the database enforces on every write. They exist because application validation can be bypassed: another service, a script, a manual fix, or a race between two requests.

## How It Works
- `NOT NULL`: value required. `UNIQUE`: no duplicates (e.g. email).
- `PRIMARY KEY` / `FOREIGN KEY`: identity and references.
- `CHECK`: any condition, e.g. `price >= 0` (MySQL enforces CHECK from 8.0.16).
- `DEFAULT` supplies a value but isn't a validation rule.
- A violating `INSERT`/`UPDATE` fails with an error and the data never lands.

## Example
Two simultaneous `POST /signup` requests with the same email both pass an app-level "does it exist?" check. The `UNIQUE` constraint lets one insert succeed and rejects the other. Catch the error (PostgreSQL code `23505`) and return 409.

```sql
CREATE TABLE products (
  id SERIAL PRIMARY KEY,
  sku TEXT UNIQUE NOT NULL,
  price NUMERIC CHECK (price >= 0)
);
```

## Watch Out
- Express validation gives friendly errors but only protects paths that go through it. Use both: app for UX, database as the last line of defense.
- "Check then insert" in code has a race. Only a `UNIQUE` constraint reliably prevents duplicates under concurrency.

## Remember
Validate in the app for users, constrain in the database for truth.

## Script Overview
- **Hook:** "Your app validates input, so why can bad data still get in?"
  - Show: face-to-camera, then a script writing straight to the database
- **Point 1:** "Constraints are rules the database enforces on every single write."
  - Show: text overlay of NOT NULL, UNIQUE, CHECK, keys
- **Point 2:** "App validation can be bypassed, or lose a race between two requests."
  - Show: two request lanes drawn on screen both passing a check
- **Point 3:** "Use both: the app for friendly errors, the database for truth."
  - Show: split screen: Express error message vs database error 23505
- **Example:** "Two signups, same email: UNIQUE accepts one and rejects the other."
  - Show: terminal with two sessions and the CREATE TABLE code block
- **Takeaway:** "Validate in the app for users, constrain in the database for truth."
  - Show: text overlay of the Remember line
