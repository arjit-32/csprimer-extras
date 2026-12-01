# Express.js Notes

Short notes with one small demo per topic (Express 5, Node 22+, CommonJS). Each topic folder has a `NOTES.md` and a demo file. They complement the longer `express-*.md` articles in this folder.

## Roadmap

| Class | Module | Topics |
| :--- | :--- | :--- |
| **01** | `class01_basics` | Getting Started & Routing, Route & Query Params (Express 5 path syntax), Responses & Static Files |
| **02** | `class02_core` | Middleware, Router & Modular Routes, Error Handling (Express 5 async errors) |
| **03** | `class03_building_apps` | Environment Variables, Input Validation (Zod 4), Sessions & Database (pointers), Modular Architecture |
| **04** | `class04_production_essentials` | Security (helmet/cors/rate-limit/trust proxy), Logging (pino), Testing (supertest), Linting & Deployment |

## Quick Start

Demos need packages, so run `npm install` first (one `package.json` per class folder).

```bash
cd class01_basics
npm install
node s1_getting_started_and_routing/RoutingDemo.js
# then try the curl commands listed at the top of each demo file

# Class 04 tests
cd ../class04_production_essentials && npm install && npm test
```

Related notes: `../auth/` (sessions/auth), `../mysql/` (SQL), `../mongo/` (MongoDB).

Note: the demos were written without access to the npm registry, so they have been syntax-checked but not run.
