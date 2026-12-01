// Run: npm install, then node RouterDemo.js
//   curl localhost:3000/api/v1/users
//   curl localhost:3000/api/v1/users/1
//   curl localhost:3000/api/v1/users/1/posts
//   curl localhost:3000/api/v1/users/9     (404)
const express = require("express");
const usersRouter = require("./usersRouter");

const app = express();
const v1 = express.Router();

v1.use("/users", usersRouter);   // /api/v1/users
app.use("/api/v1", v1);          // version prefix

app.listen(3000, () => console.log("http://localhost:3000"));
