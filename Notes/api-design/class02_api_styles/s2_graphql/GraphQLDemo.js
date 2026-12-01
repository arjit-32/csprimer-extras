// GraphQLDemo.js - GraphQL from first principles with the `graphql` library.
// We run queries straight against the schema (no HTTP server) to see the model:
// typed schema + resolvers + client-chosen fields.   Run: npm install && node GraphQLDemo.js
const { graphql, buildSchema } = require("graphql");

// ---- 1. Schema: the contract ----
const schema = buildSchema(`
  type Order { id: ID!  total: Float! }
  type User  { id: ID!  name: String!  orders: [Order!]! }
  type Query    { user(id: ID!): User  users: [User!]! }
  type Mutation { addUser(name: String!): User! }
`);

// ---- 2. Data + resolvers ----
const users = [{ id: "1", name: "Ana" }, { id: "2", name: "Bo" }];
const orders = [{ id: "a", userId: "1", total: 12 }, { id: "b", userId: "1", total: 7 }, { id: "c", userId: "2", total: 5 }];
let ordersCalls = 0; // counts how often the `orders` resolver runs

const withOrders = (u) => ({
  ...u,
  orders: () => { ordersCalls++; return orders.filter((o) => o.userId === u.id); }, // field resolver
});

const rootValue = {
  user: ({ id }) => { const u = users.find((x) => x.id === id); return u && withOrders(u); },
  users: () => users.map(withOrders),
  addUser: ({ name }) => { const u = { id: String(users.length + 1), name }; users.push(u); return withOrders(u); },
};

// ---- 3. Run some operations ----
async function run(title, source, variableValues) {
  const result = await graphql({ schema, source, rootValue, variableValues });
  console.log(`\n${title}\n  ->`, JSON.stringify(result));
}

(async () => {
  await run("1. Nested query (1 request, user + orders)", `{ user(id: "1") { name orders { total } } }`);
  await run("2. Same with a variable", `query($id: ID!) { user(id: $id) { name } }`, { id: "2" });

  ordersCalls = 0;
  await run("3. Ask only for names (no over-fetching)", `{ users { name } }`);
  console.log("  orders resolver calls:", ordersCalls, "(field not requested -> never resolved)");

  await run("4. Mutation", `mutation { addUser(name: "Cy") { id name } }`);

  await run("5. Invalid field -> `errors` array (a real server would still reply HTTP 200)", `{ user(id: "1") { age } }`);

  ordersCalls = 0;
  await run("6. N+1: orders for every user", `{ users { name orders { total } } }`);
  console.log("  orders resolver calls:", ordersCalls, "(one per user = N+1; DataLoader would batch these)");
})();
