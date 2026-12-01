// Run: npm install, then node ModularDemo.js
//   curl localhost:3000/users
//   curl -X POST -H "Content-Type: application/json" -d '{"name":"Bob","email":"bob@x.com"}' localhost:3000/users
//   repeat the POST -> 409
const express = require("express");
const userService = require("./userService");

// Controller: translates HTTP <-> service calls
const userController = {
  list: (req, res) => res.json(userService.list()),
  create: (req, res) => {
    const { name, email } = req.body ?? {};          // pick fields explicitly
    res.status(201).json(userService.create({ name, email }));
  },
};

// Routes
const userRoutes = express.Router();
userRoutes.get("/", userController.list);
userRoutes.post("/", userController.create);

// App (in a real project: app.js exports this, server.js listens)
const app = express();
app.use(express.json());
app.use("/users", userRoutes);
app.use((err, req, res, next) => res.status(err.status || 500).json({ error: err.status ? err.message : "Internal error" }));

if (require.main === module) app.listen(3000, () => console.log("http://localhost:3000"));
module.exports = app;
