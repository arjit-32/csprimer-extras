# Logging with Pino

## 1. Why Not `console.log`
Production logs need levels, structured JSON (searchable), timestamps and request context. **Pino** is fast and JSON by default.

## 2. Setup
```js
const logger = require("pino")({
  level: process.env.LOG_LEVEL || "info",
  redact: ["req.headers.authorization", "req.headers.cookie"],  // pino-http logs headers!
});
app.use(require("pino-http")({ logger }));   // one log line per request; req.log available
```
- Levels: `trace < debug < info < warn < error < fatal`.
- In handlers use `req.log.info({ userId }, "user created")` (includes the request id).
- Log objects first, message second.

## 3. Request IDs
```js
pinoHttp({ logger, genReqId: (req) => req.headers["x-request-id"] || crypto.randomUUID() })
```
Lets you trace one request across log lines (and services).

## 4. Dev vs Production
- Dev: pipe to `pino-pretty` (`node app.js | npx pino-pretty`).
- Production: **JSON to stdout**, let the platform (Docker, Cloud logs) collect it.

## 5. Gotchas
- Redact secrets/PII (tokens, cookies, passwords).
- Log errors as objects: `logger.error({ err }, "failed")` so the stack is kept.
- Don't log request bodies blindly.

Demo: `node LoggingDemo.js | npx pino-pretty` (pino-pretty fetched by npx; plain `node LoggingDemo.js` prints JSON)
