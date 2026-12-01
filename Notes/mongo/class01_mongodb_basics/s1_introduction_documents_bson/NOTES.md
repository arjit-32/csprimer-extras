# Introduction: Documents & BSON

## 1. The Model
- **Document** = JSON-like object (BSON on disk). **Collection** = group of documents. **Database** = group of collections.
- Collections have no fixed schema: documents can differ.
- Every document has a unique `_id` (auto-generated **ObjectId** if you omit it).

```js
{ _id: ObjectId("507f1f77bcf86cd799439011"), name: "Asha", tags: ["a", "b"], address: { city: "Pune" } }
```

## 2. BSON
- Binary JSON: JSON plus extra types: `ObjectId`, `Date`, `Int32/Int64`, `Decimal128`, `BinData`.
- ObjectId = 12 bytes (timestamp + random + counter), roughly time-ordered.

## 3. vs SQL
| SQL | MongoDB |
|---|---|
| database | database |
| table | collection |
| row | document |
| column | field |
| JOIN | embed, `$lookup`, or populate |
| fixed schema | flexible schema |

## 4. Gotchas
- Flexible does not mean no design: model for your queries (see s3).
- `"1"` (string) and `1` (number) are different values in a query.
- Transactions exist but need a replica set; prefer single-document atomicity.

Demo: `mongosh --file intro.mongosh.js`
