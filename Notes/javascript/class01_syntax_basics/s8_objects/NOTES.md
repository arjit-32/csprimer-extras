# Objects

## 1. Basics
```js
const p = { name: "Arjit", skills: ["C", "Java"], address: { city: "Dehradun" } };
p.email = "a@b.com";          // add
p["name"];  delete p.email;   // bracket access, delete
Object.keys(p)  Object.values(p)  Object.entries(p)
"name" in p                   // key exists?
```
- Keys are strings or symbols; values are anything.

## 2. Destructuring, spread, shorthand
```js
const { name, address: { city } } = p;   // pull out values
const copy = { ...p, age: 30 };          // shallow copy + override
const o = { name, city };                // shorthand
```

## 3. Optional chaining / nullish
```js
p.contact?.email          // undefined, no crash
p.contact?.email ?? "n/a" // default
```

## 4. Gotchas
- Objects are copied by reference: `const q = p` shares data.
- `{...p}` is shallow; use `structuredClone` for deep.
- `Object.freeze(p)` is shallow too.
- `const p` can still be mutated.
- `JSON.stringify(obj)` / `JSON.parse(str)` convert to/from a JSON **string**; it drops functions/`undefined`, turns `Date` into a string.
