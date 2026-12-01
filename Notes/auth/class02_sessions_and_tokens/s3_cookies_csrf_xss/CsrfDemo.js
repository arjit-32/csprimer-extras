// Run: node CsrfDemo.js
// Shows: why cookie auth needs CSRF protection, and a double-submit token check + Origin check
const http = require("node:http");
const crypto = require("node:crypto");

const SESSION = "demo-session-" + crypto.randomBytes(8).toString("hex");
const csrfToken = crypto.randomBytes(24).toString("base64url");
let origin; // set once the server is listening

const safeEq = (a = "", b = "") => {
  const x = Buffer.from(a), y = Buffer.from(b);
  return x.length === y.length && crypto.timingSafeEqual(x, y);
};

const server = http.createServer((req, res) => {
  const cookies = Object.fromEntries((req.headers.cookie || "").split("; ").map((c) => c.split("=")));
  if (cookies.sid !== SESSION) return res.writeHead(401).end("not logged in");
  if (req.method === "POST") { // state-changing -> must prove the request came from our page
    const originOk = req.headers.origin === origin;
    const tokenOk = safeEq(req.headers["x-csrf-token"], cookies.csrf); // header must match cookie
    if (!originOk || !tokenOk) return res.writeHead(403).end(`blocked (origin ok: ${originOk}, token ok: ${tokenOk})`);
    return res.writeHead(200).end("transferred");
  }
  res.writeHead(200).end("ok");
});

server.listen(0, async () => {
  origin = `http://127.0.0.1:${server.address().port}`;
  const post = async (label, headers) => {
    const r = await fetch(origin + "/transfer", { method: "POST", headers });
    console.log(label, r.status, await r.text());
  };
  // Browser attaches the cookies automatically, even on a request an evil site triggers.
  const cookie = `sid=${SESSION}; csrf=${csrfToken}`;
  await post("1. legit form (Origin + token):  ", { cookie, origin, "x-csrf-token": csrfToken });
  await post("2. forged, cookie only (CSRF):   ", { cookie, origin: "https://evil.example" });
  await post("3. forged, right origin no token:", { cookie, origin });
  await post("4. forged, wrong token:          ", { cookie, origin, "x-csrf-token": "guess" });
  server.close();
});
// Note: a JS-readable csrf cookie needs XSS-free pages; XSS defeats every CSRF defence.
