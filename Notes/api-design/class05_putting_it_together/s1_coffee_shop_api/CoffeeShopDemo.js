// Run: node CoffeeShopDemo.js
// Shows: CRUD + problem+json errors + bearer auth + pagination in one server
const http = require("node:http");
const drinks = [{ id: 1, name: "latte" }, { id: 2, name: "mocha" }, { id: 3, name: "tea" }];
let nextId = 4;

const server = http.createServer((req, res) => {
  const url = new URL(req.url, "http://x");
  const send = (code, obj, h = {}) => {
    const type = code >= 400 ? "application/problem+json" : "application/json";
    res.writeHead(code, { "Content-Type": type, ...h });
    res.end(obj === undefined ? undefined : JSON.stringify(obj));
  };
  const problem = (status, title, detail) => send(status, { type: "about:blank", title, status, detail });
  let raw = "";
  req.on("data", (c) => (raw += c));
  req.on("end", () => {
    if (!url.pathname.startsWith("/v1/drinks")) return problem(404, "Not Found", url.pathname);
    const id = Number(url.pathname.split("/")[3]);
    if (req.method === "GET" && !id) {
      const limit = Math.min(Number(url.searchParams.get("limit")) || 2, 100);
      const offset = Number(url.searchParams.get("offset")) || 0;
      return send(200, { data: drinks.slice(offset, offset + limit), total: drinks.length, limit, offset });
    }
    if (req.method === "GET") {
      const d = drinks.find((x) => x.id === id);
      return d ? send(200, d) : problem(404, "Not Found", `drink ${id}`);
    }
    if (req.headers.authorization !== "Bearer staff-token") return problem(401, "Unauthorized", "Bearer token required");
    if (req.method === "POST") {
      const body = JSON.parse(raw || "{}");
      if (typeof body.name !== "string" || !body.name) return problem(422, "Validation Failed", "name is required");
      const d = { id: nextId++, name: body.name };
      drinks.push(d);
      return send(201, d, { Location: `/v1/drinks/${d.id}` });
    }
    problem(405, "Method Not Allowed", req.method);
  });
});

server.listen(0, async () => {
  const base = `http://127.0.0.1:${server.address().port}/v1/drinks`;
  const auth = { Authorization: "Bearer staff-token" };
  const show = async (label, r) => console.log(label, r.status, r.headers.get("content-type"), await r.text());
  await show("1. list page 1:", await fetch(base + "?limit=2"));
  await show("2. list page 2:", await fetch(base + "?limit=2&offset=2"));
  await show("3. no token  :", await fetch(base, { method: "POST", body: "{}" }));
  await show("4. invalid   :", await fetch(base, { method: "POST", headers: auth, body: "{}" }));
  await show("5. created   :", await fetch(base, { method: "POST", headers: auth, body: '{"name":"flat white"}' }));
  await show("6. missing   :", await fetch(base + "/99"));
  server.close();
});
