// RateLimitDemo.js - token-bucket limiter in front of a server; client shows 200s then 429 + Retry-After.
// Run: node RateLimitDemo.js
const http = require("node:http");
class TokenBucket {
  constructor(capacity, refillPerSec) { this.cap = capacity; this.rate = refillPerSec; this.tokens = capacity; this.last = Date.now(); }
  take() {
    const now = Date.now();
    this.tokens = Math.min(this.cap, this.tokens + ((now - this.last) / 1000) * this.rate);
    this.last = now;
    if (this.tokens >= 1) { this.tokens -= 1; return { ok: true }; }
    return { ok: false, retryAfter: Math.ceil((1 - this.tokens) / this.rate) };
  }
}
const buckets = new Map(); // one bucket per API key
const server = http.createServer((req, res) => {
  const key = req.headers["x-api-key"] || "anon";
  if (!buckets.has(key)) buckets.set(key, new TokenBucket(3, 1)); // burst 3, then 1 req/sec
  const r = buckets.get(key).take();
  if (!r.ok) { res.writeHead(429, { "Retry-After": String(r.retryAfter) }); return res.end("slow down"); }
  res.end("ok");
});
server.listen(0, async () => {
  const url = `http://localhost:${server.address().port}/`;
  for (let i = 1; i <= 5; i++) {
    const r = await fetch(url, { headers: { "X-Api-Key": "k1" } });
    console.log(`request ${i}:`, r.status, await r.text(), r.headers.get("retry-after") ? `Retry-After=${r.headers.get("retry-after")}s` : "");
  }
  const other = await fetch(url, { headers: { "X-Api-Key": "k2" } });
  console.log("other key k2:", other.status, "(separate bucket)");
  await new Promise((r) => setTimeout(r, 1100)); // wait for refill
  console.log("after 1.1s wait, k1:", (await fetch(url, { headers: { "X-Api-Key": "k1" } })).status);
  server.close();
});
