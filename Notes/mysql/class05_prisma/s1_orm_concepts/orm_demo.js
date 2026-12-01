// ORM idea in one file: same query raw vs ORM-style. No database needed.
// Run: node orm_demo.js

// Raw SQL: you write the string, you map the rows yourself.
const rawSql = "SELECT id, name FROM users WHERE country = ? ORDER BY name ASC LIMIT 10";
const rawParams = ["IN"]; // always parameters, never string concatenation (SQL injection)

// ORM-style: describe the query as an object, the library generates SQL.
const query = {
  model: "user",
  where: { country: "IN" },
  select: { id: true, name: true },
  orderBy: { name: "asc" },
  take: 10,
};

// Tiny "ORM": turns the object into SQL + params (illustration only).
function toSql({ model, where, select, orderBy, take }) {
  const cols = Object.keys(select).join(", ");
  const keys = Object.keys(where);
  const [orderCol, dir] = Object.entries(orderBy)[0];
  return {
    sql: `SELECT ${cols} FROM ${model}s WHERE ${keys.map((k) => `${k} = ?`).join(" AND ")} ORDER BY ${orderCol} ${dir.toUpperCase()} LIMIT ${take}`,
    params: keys.map((k) => where[k]),
  };
}

const generated = toSql(query);
console.log(generated.sql === rawSql);      // true
console.log(generated.params, rawParams);   // [ 'IN' ] [ 'IN' ]

// The N+1 trap: 1 query for users + 1 per user for orders = N+1 round trips.
const users = [{ id: 1 }, { id: 2 }, { id: 3 }];
let queries = 1;               // SELECT * FROM users
for (const _u of users) queries++;  // SELECT * FROM orders WHERE user_id = ?
console.log("N+1 queries:", queries);           // 4
console.log("with include/JOIN:", 1, "or 2");    // one JOIN, or two batched queries
