# ORM Concepts

## 1. Idea
An ORM maps **tables to classes/models** and rows to objects, and builds SQL from method calls.
```js
// raw:  SELECT id, name FROM users WHERE country = ?
prisma.user.findMany({ where: { country: "IN" }, select: { id: true, name: true } });
```

## 2. Trade-offs
| ORM | Raw SQL |
|---|---|
| less boilerplate, typed results, migrations, safe parameters | full control, every SQL feature |
| hides what runs (can generate slow queries) | you see and tune every query |
| awkward for complex reports | verbose for simple CRUD |

- Common choice: ORM for CRUD, raw SQL (`$queryRaw`) for heavy reports.
- Other JS/TS ORMs: Prisma, Drizzle, Sequelize, TypeORM. Mongo's counterpart is Mongoose.

## Gotchas
- **N+1**: looping over rows and querying each one's relations; load them together (`include`/join).
- Learn the SQL underneath: you still need indexes, transactions and `EXPLAIN`.
- Never build raw SQL from strings with user input; use parameters.
