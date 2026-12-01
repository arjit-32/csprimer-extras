// The app under test. Exported, listens only when run directly.
//   node TestingDemo.js   then   curl localhost:3000/add?a=2&b=3
const express = require("express");

function add(a, b) {
  return a + b;
}

const app = express();
app.use(express.json());

app.get("/add", (req, res) => {
  const a = Number(req.query.a);
  const b = Number(req.query.b);
  if (Number.isNaN(a) || Number.isNaN(b)) return res.status(400).json({ error: "a and b must be numbers" });
  res.json({ result: add(a, b) });
});

app.post("/echo", (req, res) => res.status(201).json(req.body ?? {}));

if (require.main === module) app.listen(3000, () => console.log("http://localhost:3000"));
module.exports = { app, add };
