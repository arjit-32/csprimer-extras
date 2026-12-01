// Router module: mounted by RouterDemo.js
const { Router } = require("express");

const users = [{ id: 1, name: "Ann" }, { id: 2, name: "Bob" }];
const router = Router();

// Runs for every route here that has :id
router.param("id", (req, res, next, value) => {
  const user = users.find((u) => u.id === Number(value));
  if (!user) return res.status(404).json({ error: "user not found" });
  req.user = user;
  next();
});

router.get("/", (req, res) => res.json(users));
router.get("/:id", (req, res) => res.json(req.user));

// Nested router: /users/:id/posts  (mergeParams exposes :id here)
const posts = Router({ mergeParams: true });
posts.get("/", (req, res) => res.json({ user: req.params.id, posts: ["hello", "world"] }));
router.use("/:id/posts", posts);

module.exports = router;
