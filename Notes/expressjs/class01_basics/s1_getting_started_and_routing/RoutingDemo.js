// Run: npm install, then node RoutingDemo.js
//   curl localhost:3000/
//   curl -X POST -H "Content-Type: application/json" -d '{"name":"Ann"}' localhost:3000/users
//   curl localhost:3000/users
//   curl -X DELETE localhost:3000/users/1
const express = require("express");
const app = express();
app.use(express.json());

const users = [{ id: 1, name: "Bob" }];

app.get("/", (req, res) => res.send("Hello from Express 5"));

// Same path, several methods
app.route("/users")
  .get((req, res) => res.json(users))
  .post((req, res) => {
    const user = { id: users.length + 1, name: req.body.name };
    users.push(user);
    res.status(201).json(user);
  });

app.delete("/users/:id", (req, res) => {
  const i = users.findIndex((u) => u.id === Number(req.params.id));
  if (i === -1) return res.sendStatus(404);
  users.splice(i, 1);
  res.sendStatus(204);
});

const PORT = process.env.PORT || 3000;
app.listen(PORT, () => console.log(`Listening on ${PORT}`));
