// Run: npm install, then node LoggingDemo.js   (JSON lines; add `| npx pino-pretty` for dev)
//   curl localhost:3000/hello
//   curl -H "Authorization: Bearer secret" localhost:3000/hello   (header is redacted in the log)
//   curl localhost:3000/fail
const crypto = require("crypto");
const express = require("express");
const pino = require("pino");
const pinoHttp = require("pino-http");

const logger = pino({
  level: process.env.LOG_LEVEL || "info",
  redact: ["req.headers.authorization", "req.headers.cookie"],
});

const app = express();
app.use(pinoHttp({
  logger,
  genReqId: (req) => req.headers["x-request-id"] || crypto.randomUUID(),
}));

app.get("/hello", (req, res) => {
  req.log.info({ who: "demo" }, "handling hello"); // carries the request id
  res.json({ hello: "world" });
});

app.get("/fail", async () => {
  throw new Error("kaboom");
});

app.use((err, req, res, next) => {
  req.log.error({ err }, "request failed"); // keeps the stack
  res.status(500).json({ error: "Internal server error" });
});

app.listen(3000, () => logger.info("listening on 3000"));
