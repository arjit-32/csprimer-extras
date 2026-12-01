# Introduction & History

## 1. What is JavaScript?
- Language that adds logic/interactivity to web pages (HTML = structure, CSS = style).
- Runs in browsers and on servers (Node.js), plus desktop/mobile tooling.
- Unrelated to Java (name was marketing).

## 2. Timeline
| Year | Event |
|------|-------|
| 1995 | Brendan Eich at Netscape; Mocha -> LiveScript -> JavaScript |
| 1997 | Standardised as ECMAScript (ES1) |
| 2009 | ES5: strict mode, native `JSON` |
| 2015 | ES6/ES2015: `let`/`const`, arrow functions, classes, modules |

## 3. Key facts
- **ECMAScript** = the spec; **JavaScript** = the implementation family (V8, SpiderMonkey).
- Dynamically typed, interpreted/JIT-compiled, single-threaded.
- Run a file: `node IntroDemo.js`.

```js
console.log(typeof globalThis, process.version);
```
