# CRUD & Queries (mongosh)

## 1. CRUD
| Op | Command |
|---|---|
| Create | `insertOne(doc)`, `insertMany([..])` |
| Read | `find(filter, projection)`, `findOne(filter)` |
| Update | `updateOne(filter, {$set:..})`, `updateMany` |
| Delete | `deleteOne(filter)`, `deleteMany` |

```js
db.users.find({ age: { $gte: 18 } }, { name: 1, _id: 0 }).sort({ age: -1 }).limit(5)
db.users.updateOne({ name: "Asha" }, { $set: { age: 26 }, $inc: { logins: 1 } })
```

## 2. Query Operators
- Compare: `$gt $gte $lt $lte $eq $ne`
- Set: `$in`, `$nin`
- Logic: `$and`, `$or`, `$not` (multiple fields in one filter = implicit AND)
- Regex: `{ name: /^J/i }`

## 3. Update Operators
`$set`, `$unset`, `$inc`, `$push`, `$pull`, `$addToSet`.
Pass **only** operators in the update doc; a plain doc is an error in `updateOne`.

## 4. Projection, Sort, Limit
- Projection: `1` include, `0` exclude. Do not mix (except `_id: 0`).
- Cursor order is always: sort, then skip, then limit (whatever order you chain).
- Big `skip` is slow; page with a range on an indexed field instead.

## 5. Gotchas
- `find()` returns a cursor; mongosh prints 20 docs, use `.toArray()` for all.
- `updateMany({}, ...)` / `deleteMany({})` touch everything. Check the filter.
- No match is not an error: check `matchedCount` / `deletedCount`.
- `.pretty()` is legacy; mongosh already pretty-prints.

Demo: `mongosh --file crud.mongosh.js`
