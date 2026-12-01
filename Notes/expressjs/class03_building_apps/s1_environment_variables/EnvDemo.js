// Run: npm install, then
//   PORT=4000 node EnvDemo.js
//   node --env-file=.env EnvDemo.js      (put PORT=4000 in a .env file)
//   PORT=abc node EnvDemo.js             (fails fast)
//   curl localhost:4000/config
const express = require("express");
const { loadConfig } = require("./config");

const config = loadConfig();
const app = express();

app.get("/config", (req, res) =>
  res.json({ env: config.NODE_ENV, port: config.PORT, hasApiKey: Boolean(config.API_KEY) }) // never return the key
);

app.listen(config.PORT, () => console.log(`${config.NODE_ENV} on ${config.PORT}`));
