// Run: node HttpEssentialsDemo.js
// Shows: repeating GET / PUT / DELETE / POST and what happens to server state
const http = require("node:http");

const store = new Map(); // id -> value
let nextId = 1;

const server = http.createServer((req, res) => {
  const [, , id] = req.url.split("/"); // /items/:id
  let body = "";
  req.on("data", (c) => (body += c));
  req.on("end", () => {
    let code = 200;
    if (req.method === "PUT") store.set(id, body);
    else if (req.method === "DELETE") code = store.delete(id) ? 204 : 404;
    else if (req.method === "POST") { store.set(String(nextId++), body); code = 201; }
    else if (req.method === "GET") code = store.has(id) ? 200 : 404;
    res.writeHead(code, { "X-Echo-Method": req.method });
    res.end();
  });
});

server.listen(0, async () => {
  const base = `http://127.0.0.1:${server.address().port}/items`;
  const call = async (label, method, path = "/7") => {
    const r = await fetch(base + path, { method, body: ["PUT", "POST"].includes(method) ? "x" : undefined });
    console.log(`${label} ${method} -> ${r.status}, items on server: ${store.size}`);
  };
  console.log("--- PUT twice: same state (idempotent)");
  await call("a", "PUT"); await call("b", "PUT");
  console.log("--- GET twice: no change (safe)");
  await call("a", "GET"); await call("b", "GET");
  console.log("--- DELETE twice: same state, different status");
  await call("a", "DELETE"); await call("b", "DELETE");
  console.log("--- POST twice: state grows (NOT idempotent)");
  await call("a", "POST", ""); await call("b", "POST", "");
  server.close();
});
