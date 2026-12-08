# Our Search Box Ran SQL

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#71)
- **Why it matters:** SQL injection lets attackers read, change, or delete your whole database through one input field.

## Overview
SQL injection happens when user input is concatenated into SQL, so the input becomes part of the code. One input field can let an attacker read, change or delete the whole database.

## How It Works
- An attacker closes your string and adds their own SQL logic.
- Fix: parameterized queries send the query text and values separately, so values are never parsed as SQL.
- ORMs do this by default, but raw-query escape hatches and string-built `ORDER BY` or table names can still be vulnerable.
- Use a least-privilege database user.

## Example
```js
// vulnerable
db.query(`SELECT * FROM products WHERE name = '${req.query.q}'`);

// safe (node-postgres style)
db.query('SELECT * FROM products WHERE name = $1', [req.query.q]);
```
- Input `' OR '1'='1` makes the first query match every row; in the safe version it is just a value.

## Watch Out
- Impact: data leaks, authentication bypass, data deletion.
- Identifiers such as column or table names can't be parameterized; allowlist them.

## Key Takeaways
- Concatenated input becomes code.
- Parameterized queries keep data and code apart.
- Allowlist anything that can't be a parameter.

## Remember
Never build SQL with string concatenation; parameterize.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MITRE CWE-89: SQL injection (diagram of the weakness)](https://cwe.mitre.org/data/definitions/89) · credit: MITRE
