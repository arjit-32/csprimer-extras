# Modular Architecture

## 1. Layers
```
src/
  app.js            # builds the app (export it, no listen)
  server.js         # app.listen only
  routes/           # URL -> controller
  controllers/      # HTTP in/out: read req, call service, send res
  services/         # business logic, no req/res
  models/ or db/    # data access (Prisma/Mongoose)
  middleware/       # validate, auth, error handler
  config/           # env loading
```

| Layer | Knows about | Must not |
|---|---|---|
| Route | paths, middleware chain | contain logic |
| Controller | `req`, `res`, status codes | talk to the DB directly |
| Service | rules, data access | touch `req`/`res` |

## 2. Why
- Services are plain functions: unit-test without HTTP.
- `app.js` exported separately from `server.js` lets supertest import the app.
- Each change touches one layer.

## 3. Gotchas
- Don't over-split a tiny app; start with routes + services.
- Pick one module style (CommonJS here) and stay consistent.
- Pass explicit fields from controller to service, not the whole `req.body`.

Demo: `node ModularDemo.js` (controller + routes; logic in `userService.js`)
