// Run: npm install, then node ParamsDemo.js
//   curl localhost:3000/users/42
//   curl localhost:3000/users/abc          (400)
//   curl localhost:3000/user               and   /user/7   (optional param)
//   curl "localhost:3000/search?q=node&page=2&tag=a&tag=b"
//   curl localhost:3000/files/a/b/c.txt
const express = require("express");
const app = express();

app.get("/users/:id", (req, res) => {
  const id = Number(req.params.id);
  if (!Number.isInteger(id)) return res.status(400).json({ error: "id must be an integer" });
  res.json({ id });
});

// Express 5 optional segment: {/:id}  (Express 4 was /user/:id?)
app.get("/user{/:id}", (req, res) => res.json({ id: req.params.id ?? null }));

app.get("/search", (req, res) => {
  const { q = "", tag = [] } = req.query;
  const page = Number(req.query.page) || 1;
  res.json({ q, page, tags: [].concat(tag) }); // tag may be string or array
});

// Express 5 named wildcard
app.get("/files/*splat", (req, res) => res.json({ path: req.params.splat.join("/") }));

app.listen(3000, () => console.log("http://localhost:3000"));
