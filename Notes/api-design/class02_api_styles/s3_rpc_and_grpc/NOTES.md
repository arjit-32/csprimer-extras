# RPC and gRPC

## 1. The Idea
- **RPC** = "call a function on another machine": `getDrink(1)`, not "GET the drink resource".
- REST is **noun**-oriented (resources + verbs). RPC is **verb**-oriented (actions).
- Good for **internal service-to-service** calls and for actions that don't map to CRUD.

## 2. JSON-RPC 2.0 (simplest RPC)
```json
{ "jsonrpc": "2.0", "method": "add", "params": [2, 3], "id": 1 }
```
```json
{ "jsonrpc": "2.0", "result": 5, "id": 1 }
{ "jsonrpc": "2.0", "error": { "code": -32601, "message": "Method not found" }, "id": 1 }
```
(first response = success, second = error)
- One endpoint (`POST /rpc`), `method` names the function, `id` matches response to request.
- Plain JSON, no tooling needed. Demo uses only Node built-ins.

## 3. gRPC (modern RPC)
- Define the contract in a **`.proto`** file; client and server code is **generated** (or loaded dynamically).
- Messages are **protobuf** (compact binary, typed, field numbers), sent over **HTTP/2**.

```proto
service DrinkService {
  rpc GetDrink (DrinkRequest) returns (Drink);          // unary
  rpc ListDrinks (Empty) returns (stream Drink);        // server streaming
}
message Drink { int32 id = 1; string name = 2; double price = 3; }
```
| Call type | Shape |
| :--- | :--- |
| Unary | 1 request, 1 response |
| Server streaming | 1 request, many responses |
| Client streaming | many requests, 1 response |
| Bidirectional | both stream |

- Libraries: [`@grpc/grpc-js`](https://www.npmjs.com/package/@grpc/grpc-js) (runtime) + [`@grpc/proto-loader`](https://www.npmjs.com/package/@grpc/proto-loader) (loads `.proto` at runtime, no code generation).

## 4. REST vs GraphQL vs gRPC
| | REST | GraphQL | gRPC |
| :--- | :--- | :--- | :--- |
| Model | resources + verbs | client-shaped queries | remote functions |
| Format | JSON | JSON | protobuf (binary) |
| Browser | yes | yes | not directly (needs gRPC-Web proxy) |
| Caching | easy (HTTP) | harder | manual |
| Best for | public APIs | rich client apps | internal microservices, streaming |

## 5. Gotchas
- gRPC status codes are **not HTTP codes** (`NOT_FOUND` = 5, `DEADLINE_EXCEEDED` = 4, ...). Read `err.code`.
- Always set a **deadline** (timeout) on calls; the default is no timeout.
- Protobuf evolution: **never reuse or renumber** a field number; add new fields with new numbers.
- Binary payloads are hard to debug with curl; use `grpcurl` / reflection.

## 6. Run the Demos
```bash
node JsonRpcDemo.js          # built-ins only
npm install                  # @grpc/grpc-js + @grpc/proto-loader
node GrpcDemo.js             # server + client in one file, loopback, ephemeral port
```
`GrpcDemo.js` was not executed in the authoring sandbox (npm registry unreachable): run it once and check the output.
