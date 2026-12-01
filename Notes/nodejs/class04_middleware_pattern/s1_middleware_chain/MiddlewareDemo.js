// Run: node MiddlewareDemo.js
// Shows: a hand-written middleware chain on a plain http server (what Express does internally)
const http = require("node:http");

const logger = (req, res, next) => { console.log("   [log]", req.method, req.url); next(); };
const auth = (req, res, next) => {
  if (req.headers["x-api-key"] === "demo-key") return next(); // fake key for the demo
  res.writeHead(401).end("Unauthorized"); // stop the chain: no next()
};
const handler = (req, res) => res.writeHead(200).end("Hello from handler");

function run(middlewares, req, res) {
  let i = 0;
  const next = () => {
    const fn = middlewares[i++];
    if (fn) fn(req, res, next);
  };
  next();
}

const server = http.createServer((req, res) => run([logger, auth, handler], req, res));

server.listen(0, async () => {
  const url = `http://127.0.0.1:${server.address().port}/home`;
  let r = await fetch(url);
  console.log("1. without key:", r.status, await r.text());
  r = await fetch(url, { headers: { "x-api-key": "demo-key" } });
  console.log("2. with key   :", r.status, await r.text());
  server.close();
});
