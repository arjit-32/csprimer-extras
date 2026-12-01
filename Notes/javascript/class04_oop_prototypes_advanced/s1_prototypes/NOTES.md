# Prototypes

## 1. The Prototype Chain
- Every object has a hidden `[[Prototype]]` link to another object or `null`.
- Read it with `Object.getPrototypeOf(obj)` (`__proto__` is legacy).
- `{}` chain: `obj -> Object.prototype -> null`.

## 2. Property Lookup
`obj.x`: check `obj`, then its prototype, then its prototype's prototype ... until `null` gives `undefined`.
- **Reads** walk the chain; **writes** always create/update the property on the object itself (shadowing).

## 3. Shared Methods
```js
function Product(name) { this.name = name; }
Product.prototype.describe = function () { return this.name; };

const a = new Product("A"), b = new Product("B");
a.describe === b.describe;   // true: one shared function
```
- `new F()` creates an object whose `[[Prototype]]` is `F.prototype`.
- Methods on the prototype are shared (saves memory); methods set in the constructor are copied per instance.

## 4. Useful APIs
| API | Use |
|---|---|
| `Object.create(proto)` | new object with given prototype |
| `obj.hasOwnProperty(k)` / `Object.hasOwn(obj, k)` | own property vs inherited |
| `a.isPrototypeOf(b)` / `b instanceof F` | check chain |

## Gotchas
- `F.prototype` (property of a constructor) is not the same as `obj.[[Prototype]]` (link of an instance).
- `for...in` also lists inherited enumerable properties.
- Prototype chain is the real mechanism; `class` is syntax over it.
