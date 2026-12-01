// Run: npm install, then npm test   (or: node --test s3_testing/)
const { test } = require("node:test");
const assert = require("node:assert/strict");
const request = require("supertest");
const { app, add } = require("./TestingDemo");

test("add is a plain unit", () => {
  assert.equal(add(2, 3), 5);
});

test("GET /add returns the sum", async () => {
  const res = await request(app).get("/add").query({ a: 2, b: 3 });
  assert.equal(res.status, 200);
  assert.deepEqual(res.body, { result: 5 });
});

test("GET /add rejects bad input", async () => {
  const res = await request(app).get("/add").query({ a: "x", b: 1 });
  assert.equal(res.status, 400);
});

test("POST /echo returns 201", async () => {
  const res = await request(app).post("/echo").send({ hi: "there" });
  assert.equal(res.status, 201);
  assert.deepEqual(res.body, { hi: "there" });
});
