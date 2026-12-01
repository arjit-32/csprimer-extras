# Testing with Supertest

## 1. Idea
Test the app **without a running server**: supertest calls the app object directly.

Requirement: export the app separately from `listen()`:
```js
// app.js:    module.exports = app;
// server.js: require("./app").listen(3000);
```

## 2. Tools
| Tool | Role |
|---|---|
| `node:test` + `node:assert` | built-in runner (`node --test`), no setup, CommonJS or ESM |
| Jest / Vitest | richer runners, mocks, watch mode |
| `supertest` | HTTP assertions: `request(app).get("/x").expect(200)` |

## 3. Example
```js
const request = require("supertest");
const res = await request(app).post("/users").send({ name: "Ann" });
assert.equal(res.status, 201);
```

## 4. What to Test
- Status codes and response shape (happy path + 400/404/401).
- Validation failures.
- Keep logic in services and unit-test those directly (faster).

## 5. Gotchas
- Jest + ESM `import` needs `node --experimental-vm-modules` (or use Vitest / `node --test`).
- Don't connect to the real DB in tests: use a test DB or fake the repository.
- Don't call `app.listen` in the module under test (ports clash, open handles).

Demo: `npm test` (runs `TestingDemo.test.js`; `TestingDemo.js` exports the app)
