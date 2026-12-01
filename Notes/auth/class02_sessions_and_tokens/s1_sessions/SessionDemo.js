// Run: node SessionDemo.js
// Shows: server-side session store, cookie flags, session id regeneration on login, logout
const http = require("node:http");
const crypto = require("node:crypto");

const sessions = new Map(); // id -> { userId } (use Redis/DB in production)
const newId = () => crypto.randomBytes(32).toString("base64url"); // unguessable
const cookieOf = (id, maxAge) =>
  `sid=${id}; HttpOnly; SameSite=Lax; Path=/; Max-Age=${maxAge}` + (process.env.NODE_ENV === "production" ? "; Secure" : "");
// Secure is omitted here only because the demo runs over plain http.

const readSid = (req) => /(?:^|;\s*)sid=([^;]+)/.exec(req.headers.cookie || "")?.[1];

const server = http.createServer((req, res) => {
  const sid = readSid(req);
  if (req.method === "GET" && req.url === "/") {
    res.writeHead(200).end(sessions.has(sid) ? `hello ${sessions.get(sid).userId}` : "anonymous");
  } else if (req.method === "POST" && req.url === "/login") {
    sessions.delete(sid); // drop any pre-login id (stops session fixation)
    const id = newId(); // brand-new id after login
    sessions.set(id, { userId: "ana" }); // (credential check omitted)
    res.writeHead(200, { "Set-Cookie": cookieOf(id, 3600) }).end("logged in");
  } else if (req.method === "POST" && req.url === "/logout") {
    sessions.delete(sid); // destroy server side
    res.writeHead(200, { "Set-Cookie": cookieOf("", 0) }).end("logged out");
  } else res.writeHead(404).end();
});

server.listen(0, async () => {
  const base = `http://127.0.0.1:${server.address().port}`;
  const get = async (path, method = "GET", cookie = "") => {
    const r = await fetch(base + path, { method, headers: cookie ? { cookie } : {} });
    return { text: await r.text(), setCookie: r.headers.get("set-cookie") };
  };
  console.log("1. before login:", (await get("/")).text);
  // Attacker plants a known id before login:
  const planted = "sid=attacker-chosen-id";
  const login = await get("/login", "POST", planted);
  console.log("2. Set-Cookie:", login.setCookie);
  const mine = login.setCookie.split(";")[0];
  console.log("3. id changed on login (fixation blocked):", mine !== planted);
  console.log("4. with new cookie:", (await get("/", "GET", mine)).text);
  console.log("5. planted id works?:", (await get("/", "GET", planted)).text);
  await get("/logout", "POST", mine);
  console.log("6. after logout, old cookie:", (await get("/", "GET", mine)).text);
  server.close();
});
