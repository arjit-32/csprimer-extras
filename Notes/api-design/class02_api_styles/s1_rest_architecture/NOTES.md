# REST Architecture

## 1. Constraints
- **Client-server**: UI and data concerns are separate.
- **Stateless**: each request carries everything needed.
- **Cacheable**: responses say whether they can be cached.
- **Uniform interface**: same simple rules for every resource.
- **Layered system**: proxies/gateways can sit in between.
- *(Optional)* code on demand.

## 2. Uniform Interface
- Resources are **nouns** with URLs: `/drinks`, `/drinks/42`.
- Methods are the verbs: GET, POST, PUT, PATCH, DELETE.
- A **representation** (JSON, XML) is a snapshot of the resource, chosen via `Accept` / `Content-Type`.

## 3. CRUD Mapping
| Action | Request | Success |
| :--- | :--- | :--- |
| List | `GET /drinks` | 200 |
| Read | `GET /drinks/1` | 200 / 404 |
| Create | `POST /drinks` | 201 + `Location: /drinks/1` |
| Replace | `PUT /drinks/1` | 200 |
| Delete | `DELETE /drinks/1` | 204 |

## 4. Gotchas
- No verbs in URLs (`/createDrink`); use plural nouns.
- Return 201 with `Location` on create, 204 (no body) on delete.
- "REST" without hypermedia is common; most "REST APIs" are really HTTP+JSON.

Demo: `node RestDemo.js`
