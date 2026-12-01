# Data Modelling & Indexes

## 1. Embed vs Reference
| | Embed | Reference |
|---|---|---|
| Shape | sub-document / array inside parent | store other doc's `_id` |
| Read | one query | extra query / `$lookup` / populate |
| Use when | data read together, 1-to-few, owned by parent | shared, many-to-many, grows large |

Rule: **model around how you query**, not around how it looks in ER diagrams.

```js
// embed: address lives with the user
{ name: "Asha", address: { city: "Pune" } }
// reference: post points to author
{ title: "Hi", author: ObjectId("...") }
```

## 2. Limits
- Max document size **16 MB**.
- **Unbounded arrays** (comments, logs forever inside one doc) break this and slow updates. If it grows without limit, reference it (or bucket it).

## 3. Indexes
- Without an index: **COLLSCAN** (reads every doc). With one: **IXSCAN**.
- `_id` is always indexed. Unique index: `{ unique: true }`.
- Compound index order matters: `{ a: 1, b: 1 }` serves queries on `a` or `a+b`, not `b` alone.
- Indexes speed reads but cost write time and memory; add only for real queries.

```js
db.users.createIndex({ email: 1 }, { unique: true })
db.users.find({ email: "a@x.com" }).explain("executionStats")  // look for IXSCAN, docsExamined
```

## 4. Aggregation Basics
- A pipeline of stages, each feeding the next: `$match`, `$group`, `$sort`, `$skip`, `$limit`, `$lookup`.
- Put `$match` first so it can use an index.

```js
db.orders.aggregate([
  { $match: { status: "paid" } },
  { $group: { _id: "$userId", total: { $sum: "$amount" } } },
  { $sort: { total: -1 } }, { $limit: 3 }
])
```

## 5. Gotchas
- Pipeline order matters: `$skip` before `$limit`, not after.
- Transactions need a replica set; good modelling avoids needing them.

Demo: `mongosh --file modelling.mongosh.js`
