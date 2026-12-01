// Run: npm install, then node MiddlewareDemo.js
//   curl localhost:3000/public
//   curl localhost:3000/private                      (401)
//   curl -H "x-token: secret" localhost:3000/private (200)
//   curl -X POST -H "Content-Type: application/json" -d '{"a":1}' localhost:3000/echo
const express = require("express");
const app = express();

// 1. Global: timing logger (runs for every request, in order)
app.use((req, res, next) => {
  const start = Date.now();
  res.on("finish", () => console.log(`${req.method} ${req.url} ${res.statusCode} ${Date.now() - start}ms`));
  next();
});

app.use(express.json()); // 2. built-in body parser

// 3. Route-level middleware: only used where listed
function requireToken(req, res, next) {
  if (req.get("x-token") !== "secret") return res.status(401).json({ error: "unauthorized" });
  req.user = { name: "demo" }; // hand data to later handlers
  next();
}

app.get("/public", (req, res) => res.send("anyone"));
app.get("/private", requireToken, (req, res) => res.json({ hello: req.user.name }));
app.post("/echo", (req, res) => res.json(req.body ?? {}));

// 4. Fallback 404 (last)
app.use((req, res) => res.status(404).json({ error: "not found" }));

app.listen(3000, () => console.log("http://localhost:3000"));
