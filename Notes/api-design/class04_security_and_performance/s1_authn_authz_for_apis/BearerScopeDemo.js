// BearerScopeDemo.js - bearer tokens stored hashed, constant-time compare, scope-check middleware.
// Run: node BearerScopeDemo.js
const http = require("node:http");
const crypto = require("node:crypto");
const sha256 = (s) => crypto.createHash("sha256").update(s).digest();
// "Database": only hashes are stored. Plaintext is shown once to the client.
const issue = (user, scopes) => {
  const token = "tok_" + crypto.randomBytes(16).toString("hex");
  db.push({ hash: sha256(token), user, scopes });
  return token;
};
const db = [];
const readerToken = issue("ann", ["orders:read"]);
const writerToken = issue("bob", ["orders:read", "orders:write"]);

const authenticate = (req) => {
  const m = (req.headers.authorization || "").match(/^Bearer (.+)$/);
  if (!m) return null;
  const h = sha256(m[1]);
  return db.find((r) => crypto.timingSafeEqual(r.hash, h)) || null; // equal-length hashes
};
const requireScope = (scope, handler) => (req, res) => {
  const who = authenticate(req);
  if (!who) { res.writeHead(401, { "WWW-Authenticate": "Bearer" }); return res.end("401 unauthenticated"); }
  if (!who.scopes.includes(scope)) { res.writeHead(403); return res.end(`403 missing scope ${scope}`); }
  handler(req, res, who);
};
const routes = {
  "GET /orders": requireScope("orders:read", (q, res, who) => res.end(`orders for ${who.user}`)),
  "POST /orders": requireScope("orders:write", (q, res, who) => { res.writeHead(201); res.end(`created by ${who.user}`); }),
};
const server = http.createServer((req, res) => (routes[`${req.method} ${req.url}`] || ((q, r) => { r.writeHead(404); r.end(); }))(req, res));
server.listen(0, async () => {
  const base = `http://localhost:${server.address().port}`;
  const call = async (label, method, token) => {
    const r = await fetch(base + "/orders", { method, headers: token ? { Authorization: `Bearer ${token}` } : {} });
    console.log(label.padEnd(28), r.status, await r.text());
  };
  await call("no token, GET", "GET");
  await call("bad token, GET", "GET", "tok_nope");
  await call("reader GET", "GET", readerToken);
  await call("reader POST (no write scope)", "POST", readerToken);
  await call("writer POST", "POST", writerToken);
  server.close();
});
