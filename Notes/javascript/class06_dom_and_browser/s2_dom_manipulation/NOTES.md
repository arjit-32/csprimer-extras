# DOM Manipulation Cheatsheet

## 1. Select
| Method | Returns |
|---|---|
| `getElementById("id")` | one element or `null` |
| `querySelector(css)` | first match or `null` |
| `querySelectorAll(css)` | static **NodeList** (has `forEach`) |
| `getElementsByClassName / TagName` | **live** HTMLCollection (no `forEach`/`map`) |

```js
const title = document.querySelector("#title");
const items = document.querySelectorAll("ul li");
const arr = Array.from(document.getElementsByTagName("li")); // use array methods
```

## 2. Modify
```js
title.textContent = "New";          // text only, safe
title.innerHTML = "<b>New</b>";     // parses HTML: XSS risk with untrusted input
title.style.color = "red";          // inline style (camelCase props)
```
- `innerText` is style-aware (e.g. skips hidden text) and slower; `textContent` is raw text.

## 3. Classes and Attributes
```js
el.classList.add("a"); el.classList.remove("a"); el.classList.toggle("a"); el.classList.contains("a");
el.getAttribute("href"); el.setAttribute("href", url); el.hasAttribute("href"); el.removeAttribute("href");
```
- Prefer `classList` over assigning `className` (which replaces all classes).

## 4. Traverse
- Elements only: `children`, `firstElementChild`, `lastElementChild`, `nextElementSibling`, `previousElementSibling`, `parentElement`.
- Include text/comments: `childNodes`, `firstChild`, `nextSibling`.

## 5. Create, Add, Replace, Remove
```js
const li = document.createElement("li");
li.textContent = "Hello";
list.append(li, otherNode);      // modern, multiple args; appendChild takes one node
list.prepend(li);                // at start
old.replaceWith(newEl);          // modern; parent.replaceChild(new, old) is the old form
li.remove();                     // modern; parent.removeChild(li) is the old form
```

## 6. Gotchas
- `querySelector` returns `null` if nothing matches: check before using.
- Live collections change as you add/remove nodes; NodeList from `querySelectorAll` doesn't.
- Never put user input in `innerHTML`.

Open in browser: double-click `DomManipulationDemo.html`.
