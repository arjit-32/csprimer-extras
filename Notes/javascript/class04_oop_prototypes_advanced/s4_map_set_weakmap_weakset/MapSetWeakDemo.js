// MapSetWeakDemo.js -- run: node MapSetWeakDemo.js
// Map/Set behaviour and the WeakMap/WeakSet API limits (no GC timing relied on).
const m = new Map();
const keyObj = { id: 1 };
m.set("name", "Ann").set(keyObj, "object key").set(NaN, "nan");
console.log("map:", m.get("name"), m.get(keyObj), m.get(NaN), "size", m.size);
console.log("object key by content?", m.get({ id: 1 })); // undefined: different reference

const s = new Set([1, 2, 2, 3]);
console.log("set:", s, "| dedupe:", [...new Set("hello")].join(""));

const wm = new WeakMap();
let el = { tag: "div" };
wm.set(el, { clicks: 0 });
wm.get(el).clicks++;
console.log("weakmap:", wm.get(el), "| has:", wm.has(el), "| size:", wm.size, "| iterable:", typeof wm[Symbol.iterator]);

const ws = new WeakSet([el]);
console.log("weakset has:", ws.has(el));

try { wm.set("str", 1); } catch (e) { console.log("primitive key ->", e.constructor.name); }
el = null; // entry is now collectable (we cannot observe when)
console.log("after el = null: no way to inspect the WeakMap, by design");
