# DOM Introduction

## 1. What is the DOM?
- A live, in-memory **tree of objects** the browser builds from HTML. JavaScript uses it to read and change the page.
- It is not the HTML file itself; changing the DOM updates what is rendered.
- `document` is the root/entry point. Spec comes from W3C/WHATWG, not from JS (Node has none; JSDOM emulates it).

```
Document
 └─ <html>
     └─ <body>
         └─ <ul>
             ├─ <li>Item 1</li>
             └─ <li>Item 2</li>
```

## 2. How the Page Gets Built
1. Download HTML -> 2. parse -> 3. build **DOM**
4. Parse CSS -> **CSSOM**
5. DOM + CSSOM = **render tree** -> 6. layout -> paint

- A plain `<script>` blocks parsing; use `defer` (run after parse, in order) or `async` (run when downloaded).
- `DOMContentLoaded`: DOM ready (no images/CSS wait). `load`: everything loaded.

## 3. Node Types
| Type | `nodeType` |
|---|---|
| Element (`<div>`) | 1 |
| Attribute | 2 |
| Text | 3 |
| Comment | 8 |
| Document | 9 |
| DocumentFragment | 11 |

- Text and comments are nodes too: whitespace between tags becomes text nodes.
- `children` = elements only, `childNodes` = all nodes.
- Attributes are read through the element (`getAttribute`, `.href`), rarely as nodes.
- **DocumentFragment**: build many nodes off-DOM, insert once.

## 4. Reflow vs Repaint
- **Repaint**: appearance only (color, shadow). Cheaper.
- **Reflow**: layout changes (size, position, adding/removing nodes). Costlier, and re-triggers paint.
- Reading layout (`offsetHeight`) right after a write forces a synchronous reflow.
- Batch writes: fragment, class toggle instead of many style edits.

## 5. Gotchas
- Script in `<head>` runs before elements exist: use `defer` or put it at the end of `<body>`.
- React/Vue use a virtual DOM or compile-time tricks to minimise real DOM work.

Open in browser: double-click `DomIntroDemo.html` (output also in DevTools console).
