// Run: node RestDemo.js
// Shows: in-memory CRUD resource /drinks with correct status codes + Location
const http = require("node:http");
const drinks = new Map();
let nextId = 1;

const server = http.createServer((req, res) => {
  const id = req.url.split("/")[2];
  let raw = "";
  req.on("data", (c) => (raw += c));
  req.on("end", () => {
    const send = (code, obj, headers = {}) => {
      res.writeHead(code, { "Content-Type": "application/json", ...headers });
      res.end(obj ? JSON.stringify(obj) : undefined);
    };
    if (!req.url.startsWith("/drinks")) return send(404, { error: "not found" });
    if (req.method === "GET" && !id) return send(200, [...drinks.values()]);
    if (req.method === "POST" && !id) {
      const d = { id: nextId++, ...JSON.parse(raw) };
      drinks.set(String(d.id), d);
      return send(201, d, { Location: `/drinks/${d.id}` });
    }
    if (!drinks.has(id)) return send(404, { error: "no such drink" });
    if (req.method === "GET") return send(200, drinks.get(id));
    if (req.method === "PUT") {
      const d = { id: Number(id), ...JSON.parse(raw) };
      drinks.set(id, d);
      return send(200, d);
    }
    if (req.method === "DELETE") { drinks.delete(id); return send(204); }
    send(405, { error: "method not allowed" });
  });
});

server.listen(0, async () => {
  const base = `http://127.0.0.1:${server.address().port}`;
  const call = async (label, method, path, body) => {
    const r = await fetch(base + path, { method, body: body && JSON.stringify(body) });
    const loc = r.headers.get("location");
    console.log(label, method, path, "->", r.status, loc ? `Location: ${loc}` : "", await r.text());
  };
  await call("1.", "POST", "/drinks", { name: "latte" });
  await call("2.", "GET", "/drinks/1");
  await call("3.", "PUT", "/drinks/1", { name: "mocha" });
  await call("4.", "GET", "/drinks");
  await call("5.", "DELETE", "/drinks/1");
  await call("6.", "GET", "/drinks/1");
  server.close();
});
