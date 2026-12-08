# Our Search Box Ran SQL

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#71)
- **Why it matters:** SQL injection lets attackers read, change, or delete your whole database through one input field.

## Overview
SQL injection happens when user input is concatenated into SQL, so the input becomes part of the code. One input field can let an attacker read, change or delete the whole database.

## How It Works
- Misconception: it's just a search string, so it can't be dangerous.
- Reality: an attacker can close your string and add their own SQL logic.
- Fix: parameterized queries (prepared statements) send query text and values separately, so values are never parsed as SQL.
- ORMs do this by default, but raw-query escape hatches and string-built `ORDER BY` or table names can still be vulnerable.
- Use a least-privilege database user.

## Example
```js
// vulnerable
db.query(`SELECT * FROM products WHERE name = '${req.query.q}'`);

// safe (PostgreSQL / node-postgres style)
db.query('SELECT * FROM products WHERE name = $1', [req.query.q]);
```
Input `' OR '1'='1` makes the first query match every row; other payloads can append statements or use `UNION`. In the safe version the input is just a value to match.

## Watch Out
- Impact: data leaks, authentication bypass, data deletion; it is a common, well-known vulnerability class.
- Identifiers such as column or table names can't be parameterized; allowlist them.

## Remember
Never build SQL with string concatenation; parameterize.

## Script Overview
- **Hook:** "Our search box could run SQL, and we didn't know."
  - Show: Face-to-camera in front of a simple search input on screen.
- **Point 1:** "The attacker's quote closes your string, and then they write SQL."
  - Show: Code editor showing the concatenated query with the injected part highlighted.
- **Point 2:** "The input `' OR '1'='1` makes the query return every row."
  - Show: Text overlay of the payload next to the resulting full query.
- **Point 3:** "Parameterized queries send values separately, so they're never parsed as code."
  - Show: Code editor showing the `$1` placeholder version.
- **Example:** "A concatenated query next to a `$1` placeholder version."
  - Show: The code block in Example, vulnerable and safe versions side by side.
- **Takeaway:** "Never concatenate user input into SQL; always parameterize."
  - Show: Face-to-camera with the Remember line as a text overlay.
