# Error Handling

## 1. Three Styles
| Style | How |
|---|---|
| Callback | error-first: `(err, data) => { if (err) return ...; }` |
| Promise | `.catch(err => ...)` |
| async/await | `try { await x } catch (err) { ... }` |

```js
try { await fs.readFile("missing.txt", "utf8"); }
catch (err) { console.error(err.code, err.message); } // ENOENT
```

## 2. Errors That Escape
- `try/catch` only catches **synchronous** throws and `await`ed rejections.
- A throw inside a later callback (e.g. `setTimeout`) is not caught by an outer `try/catch`.
- Since Node 15, an **unhandled promise rejection crashes the process**, like an uncaught exception.
- EventEmitter `error` events with no listener also crash (see EventEmitter notes).

## 3. Last-Resort Handlers
```js
process.on("unhandledRejection", (reason) => { console.error(reason); process.exit(1); });
process.on("uncaughtException", (err) => { console.error(err); process.exit(1); });
```
- For **logging then exiting**, not for recovery: state may be corrupt.
- Let a process manager (PM2, Docker, systemd) restart the app.

## 4. Tips
- Throw `Error` objects (they have a stack), not strings.
- Check `err.code` (`ENOENT`, `EACCES`) rather than matching message text.

Demo: `node ErrorHandlingDemo.js`
