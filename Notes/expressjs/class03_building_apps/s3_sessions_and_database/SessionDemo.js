// Run: npm install, then node SessionDemo.js
// Use -c/-b to keep the cookie:
//   curl -c jar -X POST -H "Content-Type: application/json" -d '{"name":"Ann"}' localhost:3000/login
//   curl -b jar localhost:3000/me
//   curl -b jar -X POST localhost:3000/logout
const express = require("express");
const session = require("express-session");

// Repository: the only place that knows about storage. Swap with Prisma/Mongoose later.
const userRepo = {
  rows: [{ id: 1, name: "Ann" }],
  async findByName(name) { return this.rows.find((u) => u.name === name) ?? null; },
};

const app = express();
app.use(express.json());
app.use(session({
  secret: process.env.SESSION_SECRET || "dev-only-secret", // real secret from env
  resave: false,
  saveUninitialized: false,
  cookie: { httpOnly: true, sameSite: "lax" },
}));

app.post("/login", async (req, res) => {
  const user = await userRepo.findByName(req.body?.name);
  if (!user) return res.status(401).json({ error: "unknown user" });
  req.session.regenerate((err) => {          // new ID on login
    if (err) return res.status(500).json({ error: "session error" });
    req.session.userId = user.id;
    res.json({ ok: true });
  });
});

app.get("/me", (req, res) => {
  if (!req.session.userId) return res.status(401).json({ error: "not logged in" });
  res.json({ userId: req.session.userId });
});

app.post("/logout", (req, res) => {
  req.session.destroy(() => {
    res.clearCookie("connect.sid");
    res.json({ ok: true });
  });
});

app.listen(3000, () => console.log("http://localhost:3000"));
