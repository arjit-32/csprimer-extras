// GarbageCollectionDemo.js -- run: node GarbageCollectionDemo.js
// Reachability without depending on GC timing. Optional: node --expose-gc for a forced GC.
let big = { data: new Array(1000).fill("x") };
const strong = new Map([["k", big]]);        // strong ref
const weak = new WeakRef(big);               // weak ref
console.log("1) deref while reachable:", weak.deref() !== undefined);

big = null; // still reachable through the Map
console.log("2) after big = null, Map still holds it:", strong.get("k").data.length);

strong.delete("k"); // now unreachable -> collectable, but not guaranteed collected
console.log("3) unreachable now (collection time unspecified)");

if (typeof global.gc === "function") {
  const registry = new FinalizationRegistry((tag) => console.log("4) finalized:", tag));
  (() => { registry.register({ tmp: 1 }, "tmp-object"); })();
  // WeakRef targets stay alive until the end of the current job, so wait a tick.
  setTimeout(() => { global.gc(); setTimeout(() => console.log("5) deref after gc:", weak.deref()), 50); }, 0);
} else {
  console.log("4) run with --expose-gc to try a forced collection (result still best-effort)");
}
