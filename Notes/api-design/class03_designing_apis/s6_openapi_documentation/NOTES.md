# OpenAPI Documentation

## 1. What It Is
- OpenAPI 3.1 = a machine-readable (JSON/YAML) contract for an HTTP API.
- One file drives docs (Swagger UI, Redoc), client/server code generation, mock servers and request validation.
- Design-first (write spec, then code) or code-first (generate spec from code); either way keep it in git.

## 2. Structure
| Key | Holds |
|---|---|
| `openapi` | version, `"3.1.0"` |
| `info` | title, version |
| `servers` | base URLs |
| `paths` | `/drinks` -> `get`/`post` operations (params, `requestBody`, `responses`) |
| `components` | reusable `schemas`, `parameters`, `securitySchemes` |
- Reuse with `$ref: "#/components/schemas/Drink"`.
- 3.1 uses full JSON Schema 2020-12 (e.g. `type: ["string","null"]`, not `nullable`).

## 3. YAML Equivalent
```yaml
openapi: 3.1.0
info: { title: Drinks API, version: 1.0.0 }
paths:
  /drinks:
    post:
      operationId: createDrink
      requestBody:
        required: true
        content:
          application/json:
            schema: { $ref: "#/components/schemas/NewDrink" }
      responses:
        "201": { description: Created }
        "422": { description: Validation error }
```

## 4. Gotchas
- A spec that drifts from the code is worse than none: validate/test against it in CI.
- Document error responses and auth (`securitySchemes`), not only the happy path.
- Give every operation a unique `operationId` (used for generated client method names).

Demo: `node OpenApiDemo.js` (reads `openapi.json`)
