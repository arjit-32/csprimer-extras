// Run: npm install, then node ValidationDemo.js
//   curl -X POST -H "Content-Type: application/json" -d '{"name":"Ann","email":"ann@x.com"}' localhost:3000/users
//   curl -X POST -H "Content-Type: application/json" -d '{"name":"A","email":"bad"}' localhost:3000/users   (400)
//   curl localhost:3000/users/5      curl localhost:3000/users/abc   (400)
const express = require("express");
const { createUser, idParam } = require("./schemas");

// source: "body" | "params" | "query"
const validate = (schema, source = "body") => (req, res, next) => {
  const result = schema.safeParse(req[source]);
  if (!result.success) {
    return res.status(400).json({
      errors: result.error.issues.map((i) => ({ field: i.path.join("."), message: i.message })),
    });
  }
  // req.query is read-only in Express 5, so store parsed data separately
  req.valid = { ...req.valid, [source]: result.data };
  next();
};

const app = express();
app.use(express.json());

app.post("/users", validate(createUser), (req, res) => res.status(201).json(req.valid.body));
app.get("/users/:id", validate(idParam, "params"), (req, res) => res.json({ id: req.valid.params.id }));

app.listen(3000, () => console.log("http://localhost:3000"));
