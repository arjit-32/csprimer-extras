# Route & Query Parameters

## 1. Two Kinds
| | Route param | Query param |
|---|---|---|
| URL | `/users/42` | `/search?name=ann&page=2` |
| Defined | `"/users/:id"` | not defined in the path |
| Read | `req.params.id` | `req.query.name` |
| Use for | identify a resource | filter, sort, paginate |

- Both are always **strings** (or arrays for repeated query keys: `?tag=a&tag=b`). Convert with `Number()`.
- Express 5 default query parser is `"simple"`: no nesting like `a[b]=1`.

## 2. Path Syntax Changed in Express 5
| Express 4 | Express 5 |
|---|---|
| `/user/:id?` | `/user{/:id}` (optional part in braces) |
| `/files/*` | `/files/*splat` (wildcards must be named) |
| regex chars in paths (`(\\d+)`) | removed: validate in the handler |

Old syntax **throws at startup** on Express 5.

## 3. Snippets
```js
app.get("/users/:userId/posts/:postId", (req, res) => res.json(req.params));
app.get("/files/*splat", (req, res) => res.json(req.params.splat)); // array of segments
```

## 4. Gotchas
- Validate numbers: `Number("abc")` is `NaN` -> respond 400.
- Put specific routes before generic ones (`/users/me` before `/users/:id`).

Demo: `node ParamsDemo.js`
