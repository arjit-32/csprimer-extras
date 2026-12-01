# Callbacks, Promises, async/await

## 1. Callbacks
- A function passed in to run later; the event loop queues it when the work finishes.
- Node convention: error-first `cb(err, data)`.
- Problem: nesting ("callback hell") and scattered error handling.

```js
getUser(1, (err, user) => { if (err) return handle(err); /* nest more... */ });
```

## 2. Promises
- States: **pending -> fulfilled** (value) or **rejected** (error). Once settled, never changes.
- `.then/.catch/.finally` handlers run as microtasks.
- `.then` returns a new promise, so you can chain.

```js
getUser(1).then(u => u.name).then(console.log).catch(console.error);
```

## 3. async/await
- `async` function always returns a promise; a `throw` becomes a rejection.
- `await` pauses *that function* only, not the thread. Handle errors with `try/catch`.

```js
async function run() {
  try { const u = await getUser(1); console.log(u); }
  catch (e) { console.error(e); }
}
```

## 4. Sequential vs Parallel
- `await a(); await b();` = sequential (time = a + b). Use when b needs a's result.
- `await Promise.all([a(), b()])` = parallel (time = max). Use for independent work.

## 5. Combinators
| Method | Result | On rejection |
|---|---|---|
| `Promise.all` | array of all values | rejects at the first failure |
| `Promise.allSettled` | `{status, value/reason}` for each | never rejects |
| `Promise.race` | first to settle | first rejection wins too |
| `Promise.any` | first to fulfil | rejects only if all fail |

## 6. Gotchas
- Forgetting `await` gives you a promise, not the value.
- `await` in a `forEach` callback does not wait; use `for...of` or `Promise.all(map(...))`.
- Always end a chain with `.catch` or wrap in `try/catch` (unhandled rejection).

Demo: `node AsyncDemo.js`
