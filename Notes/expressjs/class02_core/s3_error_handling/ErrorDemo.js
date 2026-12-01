// Run: npm install, then node ErrorDemo.js
//   curl localhost:3000/users/1      (200)
//   curl localhost:3000/users/99     (404 from HttpError)
//   curl localhost:3000/boom         (500, generic message, real error logged)
//   curl localhost:3000/nope         (404 JSON)
const express = require("express");

class HttpError extends Error {
  constructor(status, message) {
    super(message);
    this.status = status;
  }
}

const app = express();
const fakeDb = { find: async (id) => (id === "1" ? { id: 1, name: "Ann" } : null) };

// Express 5: async errors reach the error handler without try/catch
app.get("/users/:id", async (req, res) => {
  const user = await fakeDb.find(req.params.id);
  if (!user) throw new HttpError(404, "User not found");
  res.json(user);
});

app.get("/boom", async () => {
  throw new Error("database password is hunter2"); // must not leak
});

app.use((req, res) => res.status(404).json({ error: "Route not found" }));

app.use((err, req, res, next) => {
  if (res.headersSent) return next(err);
  const expected = err instanceof HttpError;
  if (!expected) console.error(err); // log the real thing
  res.status(expected ? err.status : 500).json({
    error: expected ? err.message : "Internal server error",
  });
});

app.listen(3000, () => console.log("http://localhost:3000"));
