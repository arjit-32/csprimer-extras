// Run: npm install, then node SecurityDemo.js
//   curl -i localhost:3000/            (see helmet headers, no X-Powered-By)
//   curl -i -H "Origin: https://myapp.com" localhost:3000/    (Access-Control-Allow-Origin)
//   for i in 1 2 3 4 5 6; do curl -s -o /dev/null -w "%{http_code}\n" -X POST localhost:3000/login; done   (429 after 5)
//   curl -X POST -H "Content-Type: application/json" -d "$(head -c 200000 /dev/zero | tr '\0' a | sed 's/.*/{"x":"&"}/')" localhost:3000/data  (413)
const express = require("express");
const helmet = require("helmet");
const cors = require("cors");
const { rateLimit } = require("express-rate-limit");

const app = express();
app.set("trust proxy", 1); // only if really behind ONE proxy; remove for direct exposure

app.use(helmet());
app.use(cors({ origin: ["https://myapp.com"] }));
app.use(rateLimit({ windowMs: 60_000, limit: 100 }));
app.use(express.json({ limit: "100kb" }));

const loginLimiter = rateLimit({ windowMs: 60_000, limit: 5, message: { error: "Too many attempts" } });

app.get("/", (req, res) => res.json({ ok: true }));
app.post("/login", loginLimiter, (req, res) => res.status(401).json({ error: "invalid credentials" }));
app.post("/data", (req, res) => res.json({ received: true }));

app.listen(3000, () => console.log("http://localhost:3000"));
