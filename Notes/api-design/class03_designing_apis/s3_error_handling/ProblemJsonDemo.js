// ProblemJsonDemo.js - server returns application/problem+json; client branches on status.
// Run: node ProblemJsonDemo.js
const http = require("node:http");
const crypto = require("node:crypto");
const problem = (res, status, title, detail, reqId, extra = {}) => {
  res.writeHead(status, { "Content-Type": "application/problem+json", "X-Request-Id": reqId });
  res.end(JSON.stringify({ type: "about:blank", title, status, detail, request_id: reqId, ...extra }));
};
const server = http.createServer((req, res) => {
  const reqId = crypto.randomUUID().slice(0, 8);
  try {
    if (req.url === "/drinks/1") { res.writeHead(200, { "Content-Type": "application/json" }); return res.end('{"id":1}'); }
    if (req.url === "/drinks/99") return problem(res, 404, "Not Found", "drink 99 does not exist", reqId);
    if (req.url === "/bad") return problem(res, 422, "Validation failed", "price must be a number", reqId, { errors: [{ field: "price" }] });
    throw new Error("db password=secret exploded"); // internals must not leak
  } catch (err) {
    console.log(`[server log ${reqId}]`, err.message);
    problem(res, 500, "Internal Server Error", "Something went wrong. Quote the request_id to support.", reqId);
  }
});
server.listen(0, async () => {
  const base = `http://localhost:${server.address().port}`;
  for (const path of ["/drinks/1", "/drinks/99", "/bad", "/boom"]) {
    const r = await fetch(base + path);
    if (r.ok) { console.log(path, "-> OK", await r.json()); continue; }
    const p = await r.json();
    const action = r.status >= 500 ? "server error: retry with backoff" : r.status === 404 ? "show 'not found'" : "fix request, do not retry";
    console.log(path, "->", r.status, r.headers.get("content-type"), "| action:", action);
    console.log("   body:", JSON.stringify(p));
  }
  server.close();
});
