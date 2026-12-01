/**
 * OperatorsDemo - truthy/falsy, short-circuit, ??, == vs ===.
 * Run: node OperatorsDemo.js
 */
console.log("=== 1. Truthiness ===");
for (const v of [false, 0, -0, 0n, "", null, undefined, NaN, "0", [], {}]) {
  console.log(String(typeof v === "bigint" ? v + "n" : JSON.stringify(v) ?? String(v)).padEnd(10), "->", Boolean(v));
}

console.log("\n=== 2. || && ===");
console.log(undefined || 0);   // 0 (last)
console.log("a" || "b");       // "a"
console.log(true && "Ready");  // "Ready"
console.log(false && "Ready"); // false

console.log("\n=== 3. || vs ?? ===");
const count = 0;
console.log("count || 10 =", count || 10);
console.log("count ?? 10 =", count ?? 10);

console.log("\n=== 4. == vs === ===");
console.log("5 == '5'   :", 5 == "5");
console.log("5 === '5'  :", 5 === "5");
console.log("null == undefined :", null == undefined);
console.log("NaN === NaN :", NaN === NaN, "| Number.isNaN:", Number.isNaN(NaN));
