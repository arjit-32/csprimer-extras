// Run: node RealtimeDemo.js
// Shows: SSE stream read with fetch, HMAC-verified webhook, WebSocket accept key
const http = require("node:http");
const crypto = require("node:crypto");
const SECRET = "whsec_demo";
const sign = (body) => crypto.createHmac("sha256", SECRET).update(body).digest("hex");

const server = http.createServer((req, res) => {
  if (req.url === "/events") {
    res.writeHead(200, { "Content-Type": "text/event-stream", "Cache-Control": "no-cache" });
    let n = 0;
    const t = setInterval(() => {
      res.write(`data: tick ${++n}\n\n`);
      if (n === 3) { clearInterval(t); res.end(); }
    }, 50);
    return;
  }
  let raw = "";
  req.on("data", (c) => (raw += c));
  req.on("end", () => {
    const got = Buffer.from(req.headers["x-signature"] || "");
    const want = Buffer.from(sign(raw));
    const ok = got.length === want.length && crypto.timingSafeEqual(got, want);
    res.writeHead(ok ? 200 : 401).end();
  });
});

server.listen(0, async () => {
  const base = `http://127.0.0.1:${server.address().port}`;
  const r = await fetch(base + "/events");
  console.log("1. SSE content-type:", r.headers.get("content-type"));
  const dec = new TextDecoder();
  for await (const chunk of r.body) console.log("2. SSE chunk:", JSON.stringify(dec.decode(chunk)));

  const body = JSON.stringify({ event: "paid", id: 7 });
  const good = await fetch(base + "/hook", { method: "POST", body, headers: { "x-signature": sign(body) } });
  const bad = await fetch(base + "/hook", { method: "POST", body, headers: { "x-signature": "0".repeat(64) } });
  console.log("3. webhook valid signature ->", good.status, "| forged ->", bad.status);

  const key = "dGhlIHNhbXBsZSBub25jZQ==";
  const accept = crypto.createHash("sha1").update(key + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").digest("base64");
  console.log("4. Sec-WebSocket-Accept:", accept);
  server.close();
});
