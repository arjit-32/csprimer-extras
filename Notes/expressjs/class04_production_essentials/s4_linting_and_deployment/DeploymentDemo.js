// Run: npm install, then node DeploymentDemo.js
//   curl localhost:3000/health
//   Ctrl+C (SIGINT) or `kill <pid>` (SIGTERM) -> graceful shutdown message
const express = require("express");

const app = express();
app.get("/health", (req, res) => res.json({ status: "ok", uptime: process.uptime() }));
app.get("/slow", (req, res) => setTimeout(() => res.send("done"), 3000)); // in-flight request during shutdown

const PORT = process.env.PORT || 3000;
const server = app.listen(PORT, () => console.log(`pid ${process.pid} listening on ${PORT}`));

function shutdown(signal) {
  console.log(`${signal} received, closing server...`);
  server.close(() => {            // waits for in-flight requests
    console.log("closed cleanly");
    process.exit(0);
  });
  setTimeout(() => process.exit(1), 10_000).unref(); // force exit if stuck
}
process.on("SIGTERM", () => shutdown("SIGTERM"));
process.on("SIGINT", () => shutdown("SIGINT"));
