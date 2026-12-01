# Linting & Deployment Basics

## 1. Linting (ESLint)
- Finds bugs and style problems before runtime (unused vars, undefined names).
- Current config format: flat `eslint.config.js` (`.eslintrc.*` is legacy).
- Setup: `npm install -D eslint`, then `npx eslint .`; add `"lint": "eslint ."` to scripts.
- Pair with Prettier for formatting if you want; run lint in CI.

```js
// eslint.config.js (CommonJS, minimal)
const js = require("@eslint/js");   // npm i -D @eslint/js globals
const globals = require("globals");
module.exports = [js.configs.recommended, { languageOptions: { globals: globals.node } }];
```

## 2. Before Deploying
- `NODE_ENV=production`; config from env vars.
- Listen on `process.env.PORT`.
- `GET /health` endpoint for the platform.
- `app.set("trust proxy", 1)` behind a proxy.
- JSON logs to stdout; helmet, rate limit on.
- **Graceful shutdown** on `SIGTERM`: stop accepting, finish requests, exit.

## 3. Where to Run
| Option | Notes |
|---|---|
| PaaS (Render, Railway, Fly...) | push code, set env vars |
| VPS + `pm2` + nginx | `pm2 start app.js`, `pm2 startup` (run the command it prints) |
| Docker | portable image |

## 4. Minimal Dockerfile
```dockerfile
FROM node:24-alpine
WORKDIR /app
ENV NODE_ENV=production
COPY package*.json ./
RUN npm ci --omit=dev
COPY . .
USER node
CMD ["node", "app.js"]
```
Add `.dockerignore` with `node_modules` and `.env` (else secrets get copied into the image).

## 5. Gotchas
- `npm ci --omit=dev` (old `--only=production` is deprecated).
- Never commit `.env`; give secrets to the platform.
- Don't run as root in the container.

Demo: `node DeploymentDemo.js`
