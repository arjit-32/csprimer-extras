// Run: node BufferDemo.js
// Shows: create, encodings, fixed size truncation, bytes vs characters, equals/concat
const zeros = Buffer.alloc(4);
console.log("1. alloc(4)           :", zeros);

const buf = Buffer.from([0x48, 0x65, 0x6c, 0x6c, 0x6f]);
console.log("2. toString utf8/hex/b64:", buf.toString(), buf.toString("hex"), buf.toString("base64"));
console.log("3. from base64         :", Buffer.from("SGVsbG8=", "base64").toString());

buf.write("World", 1); // writes from index 1, truncated at buffer length
console.log("4. write('World', 1)   :", buf.toString(), "(buffer cannot grow)");

console.log("5. 'é' chars vs bytes  :", "é".length, "vs", Buffer.byteLength("é"));
console.log("6. emoji chars vs bytes:", "😀".length, "vs", Buffer.byteLength("😀"));

const a = Buffer.from("abc");
console.log("7. a === copy? equals? :", a === Buffer.from("abc"), a.equals(Buffer.from("abc")));
console.log("8. concat              :", Buffer.concat([a, Buffer.from("def")]).toString());
console.log("9. is a Uint8Array     :", a instanceof Uint8Array, "| a[0] =", a[0]);
