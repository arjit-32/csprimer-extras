# Input Validation with Zod

## 1. Why
Never trust `req.body`, `req.params`, `req.query`. Validate at the edge, then use clean typed data.

## 2. Zod 4 Basics
```js
const { z } = require("zod");
const userSchema = z.object({
  name: z.string().min(2),
  email: z.email(),                       // Zod 4: top-level z.email()
  age: z.number().int().min(0).optional(),
});
const result = userSchema.safeParse(req.body);
if (!result.success) return res.status(400).json({ errors: result.error.issues });
const data = result.data;                 // validated, unknown keys stripped
```
- Use `safeParse` (returns `{ success, data | error }`), not try/catch.
- Zod 4: `error.issues` (the old `error.errors` is gone).

## 3. Reusable Middleware
Wrap a schema in `validate(schema)` that replaces `req.body` with the parsed data (see demo).

## 4. Gotchas
- `req.params` / `req.query` values are **strings**: use `z.coerce.number()`.
- Body parser (`express.json()`) must run first.
- Validate shape in Zod, business rules (email unique) in the service/DB.
- Return 400 with issues; don't echo raw input back into HTML.

Demo: `node ValidationDemo.js` (uses `schemas.js`)
