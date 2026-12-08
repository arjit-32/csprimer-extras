# MongoDB Wasn't the Safe Database We Thought

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#72)
- **Why it matters:** "No SQL" does not mean "no injection"; query operators in JSON input can bypass checks.

## Overview
"No SQL" does not mean "no injection". MongoDB queries are objects, so user-supplied JSON can carry query operators instead of plain values.

## How It Works
- With `express.json()`, a body of `{"password": {"$ne": null}}` becomes an object, not a string.
- `$ne: null` matches any document whose password is not null, so the check passes.
- Query-string parsers can build nested objects too (`?password[$ne]=x`).
- Fixes: validate types (Zod/Joi), cast with `String(value)`, never use `$where` with user input, and compare password hashes in code, not in the query.

## Example
```js
// vulnerable
const user = await Users.findOne({
  email: req.body.email,
  password: req.body.password,
});
// body: { "email": "admin@site.com", "password": { "$ne": null } }
```
- `password` is an object, so Mongo reads `$ne` as an operator and the admin matches. Fix: require both fields to be strings.

## Watch Out
- Login bypass hits apps whose authors assumed NoSQL was immune.
- No SQL syntax is not the same as no injection.

## Key Takeaways
- JSON from users can contain operators, not just values.
- Validate and cast input types before querying.
- Never match passwords inside the query.

## Remember
Validate input types, because objects from users can be operators.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Sourcery: NoSQL injection (sequence diagram of operator login bypass)](https://sourcery.ai/security/categories/nosql_injection) · credit: Sourcery
- [PortSwigger Web Security Academy: NoSQL injection](https://portswigger.net/web-security/nosql-injection) · credit: PortSwigger
