// ResourceDesignDemo.js - /orders: POST 201+Location, PUT vs PATCH, action sub-resource, 409/422.
// Run: node ResourceDesignDemo.js
const http = require("node:http");
const orders = new Map();
let nextId = 1;
const send = (res, code, body, headers = {}) => {
  res.writeHead(code, { "Content-Type": "application/json", ...headers });
  res.end(body === undefined ? "" : JSON.stringify(body));
};
const server = http.createServer((req, res) => {
  let raw = "";
  req.on("data", (c) => (raw += c));
  req.on("end", () => {
    const body = raw ? JSON.parse(raw) : {};
    const m = req.url.match(/^\/orders(?:\/(\d+))?(\/cancel)?$/);
    if (!m) return send(res, 404, { error: "not found" });
    const [, id, cancel] = m;
    if (req.method === "POST" && !id) {
      if (typeof body.item !== "string" || !(body.qty > 0)) return send(res, 422, { error: "item string and qty > 0 required" });
      const o = { id: nextId++, item: body.item, qty: body.qty, status: "new" };
      orders.set(o.id, o);
      return send(res, 201, o, { Location: `/orders/${o.id}` });
    }
    const o = orders.get(Number(id));
    if (!o) return send(res, 404, { error: "no such order" });
    if (req.method === "POST" && cancel) {
      if (o.status === "cancelled") return send(res, 409, { error: "already cancelled" });
      o.status = "cancelled";
      return send(res, 200, o);
    }
    if (req.method === "PUT") { // replace: fields not sent are dropped
      const n = { id: o.id, item: body.item, status: "new" };
      orders.set(o.id, n);
      return send(res, 200, n);
    }
    if (req.method === "PATCH") { // merge: fields not sent are kept
      Object.assign(o, body, { id: o.id });
      return send(res, 200, o);
    }
    if (req.method === "GET") return send(res, 200, o);
    send(res, 405, { error: "method not allowed" });
  });
});
server.listen(0, async () => {
  const base = `http://localhost:${server.address().port}`;
  const call = async (label, method, path, body) => {
    const r = await fetch(base + path, { method, body: body && JSON.stringify(body) });
    const loc = r.headers.get("location");
    console.log(`${label}: ${r.status}${loc ? " Location=" + loc : ""}`, await r.text());
  };
  await call("POST create     ", "POST", "/orders", { item: "tea", qty: 2 });
  await call("POST invalid    ", "POST", "/orders", { item: "tea", qty: -1 });
  await call("PATCH merge     ", "PATCH", "/orders/1", { qty: 5 });
  await call("PUT replace     ", "PUT", "/orders/1", { item: "coffee" });
  await call("POST cancel     ", "POST", "/orders/1/cancel");
  await call("POST cancel 2nd ", "POST", "/orders/1/cancel");
  await call("GET missing     ", "GET", "/orders/99");
  server.close();
});
