// EtagDemo.js - ETag + conditional GET (200 then 304) and If-Match (412 on stale write).
// Run: node EtagDemo.js
const http = require("node:http");
const crypto = require("node:crypto");
let drink = { id: 1, name: "latte", price: 4.5 };
const etag = () => `"${crypto.createHash("sha1").update(JSON.stringify(drink)).digest("hex").slice(0, 8)}"`;
const server = http.createServer((req, res) => {
  let raw = "";
  req.on("data", (c) => (raw += c));
  req.on("end", () => {
    if (req.method === "GET") {
      const tag = etag();
      if (req.headers["if-none-match"] === tag) { res.writeHead(304, { ETag: tag }); return res.end(); }
      res.writeHead(200, { ETag: tag, "Cache-Control": "private, max-age=0, must-revalidate", Vary: "Accept-Encoding" });
      return res.end(JSON.stringify(drink));
    }
    if (req.method === "PUT") {
      if (req.headers["if-match"] !== etag()) { res.writeHead(412); return res.end("stale: refetch and retry"); }
      drink = { ...drink, ...JSON.parse(raw) };
      res.writeHead(200, { ETag: etag() });
      return res.end(JSON.stringify(drink));
    }
    res.writeHead(405); res.end();
  });
});
server.listen(0, async () => {
  const url = `http://localhost:${server.address().port}/drinks/1`;
  const r1 = await fetch(url);
  const tag = r1.headers.get("etag");
  console.log("GET 1:", r1.status, tag, await r1.text());
  const r2 = await fetch(url, { headers: { "If-None-Match": tag } });
  console.log("GET 2 (If-None-Match):", r2.status, "body length", (await r2.text()).length);

  const put = (t, price) => fetch(url, { method: "PUT", headers: { "If-Match": t }, body: JSON.stringify({ price }) });
  const a = await put(tag, 5); // client A: fresh tag
  console.log("PUT A (If-Match ok):", a.status, await a.text());
  const b = await put(tag, 6); // client B: still holds the old tag
  console.log("PUT B (stale If-Match):", b.status, await b.text());
  server.close();
});
