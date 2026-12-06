# MongoDB Wasn't the Safe Database We Thought

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#72)
- **Why it matters:** "No SQL" does not mean "no injection"; query operators in JSON input can bypass checks.

## Overview
"No SQL" does not mean "no injection". MongoDB queries are objects, so user-supplied JSON can carry query operators instead of plain values.

## How It Works
- Misconception: we use MongoDB, so injection isn't a problem.
- With `express.json()`, a body of `{"password": {"$ne": null}}` becomes an object, not a string.
- `$ne: null` matches any document whose password is not null, so the check passes.
- Query-string parsers can build nested objects too (`?password[$ne]=x`).
- Fixes: validate types (Zod/Joi), cast explicitly (`String(value)`), reject keys starting with `$`, never use `$where` with user input, and compare password hashes in code, not in the query.

## Example
```js
// vulnerable
const user = await Users.findOne({
  email: req.body.email,
  password: req.body.password,
});
// body: { "email": "admin@site.com", "password": { "$ne": null } }
```
`password` is an object, Mongo reads `$ne` as an operator, and the admin document matches without the password. Fix: check both fields are strings first.

## Watch Out
- Login bypass and data exposure hit apps whose authors assumed NoSQL was immune.
- Don't confuse "no SQL syntax" with "no injection".

## Remember
Validate input types, because objects from users can be operators.

## Script Overview
- **Hook:** "MongoDB has no SQL, so no injection? Wrong."
  - Show: Face-to-camera, then a text overlay: "NoSQL = no injection?" with a red X.
- **Point 1:** "Send the password as `{ "$ne": null }` and it becomes an operator, not a string."
  - Show: Text overlay of the JSON request body with `$ne` highlighted.
- **Point 2:** "Mongo reads it as "password not equal to null", which matches the admin."
  - Show: Code editor on the `findOne` call, with the matched admin document shown.
- **Point 3:** "Login is bypassed with no password; validate that inputs are strings."
  - Show: Code editor adding `typeof password === 'string'` or a Zod schema.
- **Example:** "A `findOne` login query given a `$ne` object."
  - Show: The code block in Example, with the request body in the comment highlighted.
- **Takeaway:** "In Mongo, user input can be an operator; validate your types."
  - Show: Face-to-camera with the Remember line as a text overlay.
