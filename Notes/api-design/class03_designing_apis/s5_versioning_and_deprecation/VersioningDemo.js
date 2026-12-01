// VersioningDemo.js - /v1 and /v2 handlers; v1 responses carry Deprecation + Sunset headers.
// Run: node VersioningDemo.js
const http = require("node:http");
const drink = { id: 1, name: "latte", price_cents: 450 };
const handlers = {
  v1: () => ({ id: drink.id, name: drink.name, price: drink.price_cents / 100 }), // old shape
  v2: () => ({ id: drink.id, name: drink.name, price: { amount: drink.price_cents, currency: "USD" } }), // breaking change
};
const server = http.createServer((req, res) => {
  const m = req.url.match(/^\/(v1|v2)\/drinks\/1$/);
  if (!m) { res.writeHead(404); return res.end(); }
  const headers = { "Content-Type": "application/json" };
  if (m[1] === "v1") {
    headers.Deprecation = "@1767225600"; // RFC 9745: when it was deprecated (2026-01-01T00:00:00Z)
    headers.Sunset = "Wed, 01 Jul 2026 00:00:00 GMT"; // RFC 8594
    headers.Link = '</v2/drinks/1>; rel="successor-version"';
  }
  res.writeHead(200, headers);
  res.end(JSON.stringify(handlers[m[1]]()));
});
server.listen(0, async () => {
  const base = `http://localhost:${server.address().port}`;
  for (const v of ["v1", "v2"]) {
    const r = await fetch(`${base}/${v}/drinks/1`);
    console.log(`--- ${v} ---`);
    console.log("body:       ", await r.text());
    console.log("Deprecation:", r.headers.get("deprecation"));
    console.log("Sunset:     ", r.headers.get("sunset"));
    console.log("Link:       ", r.headers.get("link"));
    if (r.headers.get("sunset")) console.log("WARNING: migrate before", new Date(r.headers.get("sunset")).toISOString());
  }
  server.close();
});
