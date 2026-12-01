/**
 * StringsDemo - common string methods and gotchas.
 * Run: node StringsDemo.js
 */
const str = "Arjit Sharma is my name.";

console.log("=== 1. Basics ===");
console.log(`length=${str.length}, slice(0,5)="${str.slice(0, 5)}", at(-1)="${str.at(-1)}"`);

console.log("\n=== 2. Search ===");
console.log(str.includes("Sharma"), str.startsWith("A"), str.indexOf("Sharma"), str.indexOf("zzz"));

console.log("\n=== 3. replace vs replaceAll ===");
console.log("a-a-a".replace("a", "X"), "|", "a-a-a".replaceAll("a", "X"));

console.log("\n=== 4. split / join ===");
console.log("a b c".split(" "), "HELLO".split(""), ["x", "y"].join(" # "));

console.log("\n=== 5. Immutability ===");
let s = "abc";
s[0] = "X";
console.log("after s[0]='X':", s);

console.log("\n=== 6. UTF-16 length ===");
console.log("emoji length:", "😀".length, "code point:", "😀".codePointAt(0));

console.log("\n=== 7. Compare ===");
console.log("a".localeCompare("a"), "a" === "a");
