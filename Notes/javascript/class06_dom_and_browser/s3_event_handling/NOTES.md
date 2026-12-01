# Event Handling

## 1. Listeners
```js
btn.addEventListener("click", (e) => { /* ... */ });
btn.removeEventListener("click", handler);   // needs the same function reference
```
- Many listeners per element are fine (`onclick = ` overwrites).
- Options: `{ once: true }` (fire once), `{ passive: true }` (promise not to call `preventDefault`; helps scroll/touch), `{ capture: true }`.

## 2. Event Object
| Property | Meaning |
|---|---|
| `e.type` | `"click"`, `"keydown"` ... |
| `e.target` | element where it happened |
| `e.currentTarget` | element the listener is on |
| `e.clientX/Y` | mouse position |
| `e.key` | key pressed (keyboard events) |

## 3. Common Events
`click`, `submit`, `change`, `input`, `keydown/keyup`, `mousemove`, `scroll`, `focus/blur`, `touchstart`.
- Keyboard: `e.key` gives the key; `e.target.value` is the input's value. In `keydown` the value does **not** yet include the new char (use `input` event for the updated value).

## 4. Event Flow (3 phases)
1. **Capture**: document -> down to target
2. **Target**
3. **Bubble**: target -> back up to document (default for listeners)

- `e.stopPropagation()` stops further travel.
- Not every event bubbles (`focus`, `blur` don't; use `focusin/focusout`).

## 5. preventDefault
- Cancels the browser's default action: link navigation, form submit.
- Does not stop propagation (they are separate).

## 6. Delegation
- One listener on a parent handles all children, including ones added later.

```js
ul.addEventListener("click", (e) => {
  const li = e.target.closest("li");   // safer than checking tagName
  if (li && ul.contains(li)) console.log(li.textContent);
});
```

## 7. Gotchas
- `e.target` can be a child inside the element you want (e.g. `<span>` in a `<li>`): use `closest()`.
- `tagName` is uppercase (`"LI"`).
- Anonymous functions can't be removed later.

Open in browser: double-click `EventHandlingDemo.html`, click the button and watch the log order.
