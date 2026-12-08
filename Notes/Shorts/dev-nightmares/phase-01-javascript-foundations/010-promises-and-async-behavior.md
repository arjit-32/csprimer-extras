# One Missing `await` Changed Everything

- **Series:** Dev Nightmares → Phase 1 — JavaScript: The Foundations Behind Backend Bugs (#10)
- **Why it matters:** A forgotten `await` yields a Promise instead of a value and silently skips error handling.

## Overview
An async function returns a Promise immediately. Forget `await` and you hold the Promise instead of the value, and the surrounding `try/catch` never sees its rejection.

## How It Works
- **Misconception:** calling an async function returns its result.
- **Reality:** it returns a Promise right away and the body continues in the background.
- `user.name` on that Promise is `undefined`; `await getUser()` gives the actual user.
- The `try` block ends before the promise rejects, so `catch` never runs.
- In Node 15+, an unhandled rejection crashes the process by default.

## Example
```js
async function getUser() { return { name: "Ana" }; }

const user = getUser();
console.log(user.name);   // undefined (it's a Promise)

try {
  saveToDb(data);          // async, not awaited
} catch (e) {              // never catches the rejection
}
```
Without `await`, both the value and the error are lost.

## Watch Out
- Responses sent before the DB write finishes, data returned as `{}`, swallowed errors, or sudden crashes from unhandled rejections.
- Missing `await` in `forEach` is a variant: `forEach` doesn't wait.

## Remember
An async function returns a Promise, so `await` it or you lose both the value and the errors.

## Script Overview
- **Hook:** "One missing await, and your API returns an empty object with no error."
  - Show: Terminal: `user.name` prints undefined.
- **Point 1:** "An async function returns a Promise immediately, not the data."
  - Show: Terminal: `console.log(getUser())` prints `Promise { ... }`.
- **Point 2:** "A try/catch cannot catch a rejection that arrives after the block ends."
  - Show: Code: the unawaited `saveToDb(data)` inside try/catch.
- **Point 3:** "In modern Node, an unhandled rejection can crash the whole process."
  - Show: Terminal showing the unhandled rejection crash output.
- **Example:** "Without await, you lose both the value and the error."
  - Show: The Example code block, with the two lost results marked.
- **Takeaway:** "Forget await and you lose the value and the errors."
  - Show: Face-to-camera with the Remember line as text.
