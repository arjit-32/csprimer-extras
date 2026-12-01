# Environment Variables

## 1. Why
Config and secrets (ports, DB URLs, API keys) differ per environment and must **not** be committed.

## 2. Loading `.env` (Node 20.6+/22)
```bash
node --env-file=.env app.js          # no package needed
```
```js
process.loadEnvFile();               // or load from code (throws if file missing)
console.log(process.env.PORT);
```
- `dotenv` package is the older alternative: `require("dotenv").config()`.
- Values are always **strings**: `Number(process.env.PORT)`.

## 3. Good Habits
- Commit `.env.example` (names only), add `.env` to `.gitignore`.
- Validate once at startup in a `config.js`; fail fast if something is missing.
- `NODE_ENV=production` for deployment. Real secrets in the host's secret manager.

## 4. Gotchas
- Variables already set in the shell win over the file.
- Never log secrets; never ship `.env` in a Docker image (use `.dockerignore`).

Demo: `node EnvDemo.js` (uses `config.js`)
