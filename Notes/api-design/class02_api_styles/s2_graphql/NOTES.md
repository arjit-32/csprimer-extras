# GraphQL

## 1. The Idea
- **One endpoint**, one **schema** (typed), and the **client chooses the fields**.
- REST: the server decides the response shape. GraphQL: the client asks for exactly what the screen needs.

| Problem in REST | GraphQL answer |
| :--- | :--- |
| **Over-fetching**: endpoint returns 20 fields, screen needs 2 | ask only for those 2 |
| **Under-fetching**: user + orders = 2+ round trips | nested query in 1 request |

## 2. Schema, Query, Mutation
```graphql
type Order { id: ID!, total: Float! }
type User  { id: ID!, name: String!, orders: [Order!]! }
type Query    { user(id: ID!): User  users: [User!]! }
type Mutation { addUser(name: String!): User! }      # writes go here
```
```graphql
query { user(id: "1") { name orders { total } } }
```
```json
{ "data": { "user": { "name": "Ana", "orders": [ { "total": 12 } ] } } }
```
- `!` means non-null. Variables (`$id`) keep the query text constant and the values separate.

## 3. How It Runs
- Server resolves each requested field with a **resolver** (a function). Fields not asked for are **never resolved**.
- Library: [`graphql`](https://www.npmjs.com/package/graphql) (graphql-js) validates the query against the schema, then runs the resolvers.
- In production you wrap it in an HTTP server (Apollo Server, graphql-http, Yoga) that accepts `POST /graphql { query, variables }`.

## 4. Gotchas
- **Errors come back with HTTP 200** and an `errors` array next to `data`. Always check the body.
- **N+1**: `users { orders }` calls the `orders` resolver once per user. Fix with batching (**DataLoader**: collect ids, one `WHERE user_id IN (...)`).
- **Caching is harder**: everything is `POST /graphql`, so HTTP/CDN caching does not apply by default (persisted queries / `GET` help).
- Expensive nested queries can hurt: add **depth/complexity limits**, and do authorization **per field/resolver**, not only at the endpoint.
- Not a replacement for REST everywhere: great for rich clients with varied data needs, overkill for a simple public CRUD API.

## 5. Run the Demo
```bash
npm install          # installs graphql
node GraphQLDemo.js  # runs queries directly against the schema, no HTTP server needed
```
Demo not executed in the authoring sandbox (npm registry unreachable), so run it once and check the output.
