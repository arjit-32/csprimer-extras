# One Missing `await` Changed Everything

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#10)
- **Why it matters:** A forgotten `await` yields a Promise instead of a value and silently skips error handling.

## Overview
An async function returns a Promise immediately. Forget `await` and you hold the Promise instead of the value, and the surrounding `try/catch` never sees its rejection.

## How It Works
- An async function returns a Promise right away, and the work continues in the background.
- `user.name` on that Promise is `undefined`; `await getUser()` gives the real user.
- The `try` block ends before the promise rejects, so `catch` never runs.
- In Node 15+, an unhandled rejection crashes the process by default.

## Example
```js
async function getUser() { return { name: "Ana" }; }

const user = getUser();
console.log(user.name);   // undefined (it's a Promise)

try { saveToDb(data); }   // async, not awaited
catch (e) { /* never catches the rejection */ }
```

## Watch Out
- Responses sent before the DB write finishes, swallowed errors, or sudden crashes from unhandled rejections.
- `forEach` doesn't wait for async callbacks either.

## Key Takeaways
- Async functions return Promises, not values.
- No `await` means no value and no error handling.
- Await it, or return it.

## Remember
An async function returns a Promise, so `await` it or you lose both the value and the errors.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Jake Archibald: the gotcha of unhandled promise rejections](https://jakearchibald.com/2023/unhandled-rejections/) · credit: Jake Archibald
- [javascript.info: async/await](https://javascript.info/async-await) · credit: javascript.info
