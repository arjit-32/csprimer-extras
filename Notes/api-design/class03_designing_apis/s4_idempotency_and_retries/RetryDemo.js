// RetryDemo.js - flaky server + client retrying with backoff+jitter; idempotency key prevents double charge.
// Run: node RetryDemo.js
const http = require("node:http");
let hits = 0, charges = 0;
const saved = new Map(); // Idempotency-Key -> stored response
const server = http.createServer((req, res) => {
  if (req.url === "/flaky") { // fails twice, then succeeds
    hits++;
    res.writeHead(hits < 3 ? 503 : 200); return res.end(hits < 3 ? "busy" : "ok");
  }
  if (req.url === "/charges" && req.method === "POST") {
    const key = req.headers["idempotency-key"];
    if (key && saved.has(key)) { res.writeHead(200, { "Idempotent-Replay": "true" }); return res.end(saved.get(key)); }
    charges++;
    const body = JSON.stringify({ charge: charges, amount: 500 });
    if (key) saved.set(key, body);
    res.writeHead(201); return res.end(body);
  }
  res.writeHead(404); res.end();
});
const sleep = (ms) => new Promise((r) => setTimeout(r, ms));
async function retry(fn, max = 4) {
  for (let attempt = 0; ; attempt++) {
    try {
      const r = await fn();
      if (r.status < 500 || attempt === max) return r;
      console.log(`attempt ${attempt + 1}: ${r.status}, retrying`);
    } catch (e) { if (attempt === max) throw e; console.log(`attempt ${attempt + 1}: ${e.name}, retrying`); }
    const delay = Math.random() * Math.min(1000, 50 * 2 ** attempt); // full jitter
    console.log(`  wait ${Math.round(delay)}ms`);
    await sleep(delay);
  }
}
server.listen(0, async () => {
  const base = `http://localhost:${server.address().port}`;
  console.log("--- retry GET /flaky ---");
  const r = await retry(() => fetch(base + "/flaky", { signal: AbortSignal.timeout(2000) }));
  console.log("final:", r.status, await r.text());

  console.log("--- POST /charges sent twice (lost response), same key ---");
  const key = crypto.randomUUID();
  for (let i = 1; i <= 2; i++) {
    const c = await fetch(base + "/charges", { method: "POST", headers: { "Idempotency-Key": key } });
    console.log(`send ${i}:`, c.status, await c.text());
  }
  console.log("charges created:", charges, "(1 = not double-charged)");
  server.close();
});
