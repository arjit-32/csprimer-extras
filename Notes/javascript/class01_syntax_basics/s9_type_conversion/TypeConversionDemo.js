/**
 * TypeConversionDemo - implicit vs explicit conversion and gotchas.
 * Run: node TypeConversionDemo.js
 */
console.log("=== 1. Implicit ===");
console.log('"3" + 2 =', "3" + 2);
console.log('"4" - 2 =', "4" - 2, '| "4" * 2 =', "4" * 2);
console.log("true + 1 =", true + 1);
console.log("5 == '5' :", 5 == "5", "| 5 === '5' :", 5 === "5");

console.log("\n=== 2. Explicit ===");
console.log(String(89), Number("5"), Number("Hello"), Boolean(0), !!"hello");

console.log("\n=== 3. parseInt vs Number ===");
console.log(parseInt("100.30", 10), parseFloat("100.30"), parseInt("12px", 10), Number("12px"));

console.log("\n=== 4. Surprises ===");
console.log(Number(""), Number(null), Number(undefined), typeof NaN);

console.log("\n=== 5. toFixed returns a string ===");
const t = (100).toFixed(2);
console.log(t, typeof t, "->", +t, typeof +t);
