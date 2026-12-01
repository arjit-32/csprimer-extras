// Run: node DataFormatsDemo.js
// Shows: JSON vs hand-packed binary size, plus big-int and date pitfalls
const user = { id: 12345, age: 30, active: true };
const json = JSON.stringify(user);

// Protobuf-style idea: fixed schema (id u32, age u8, active u8), no field names on the wire
const bin = Buffer.alloc(6);
bin.writeUInt32BE(user.id, 0);
bin.writeUInt8(user.age, 4);
bin.writeUInt8(user.active ? 1 : 0, 5);

console.log("1. JSON  :", json, "->", Buffer.byteLength(json), "bytes");
console.log("2. binary:", bin.toString("hex"), "->", bin.length, "bytes");
console.log("3. decode:", { id: bin.readUInt32BE(0), age: bin[4], active: bin[5] === 1 });

console.log("4. big int:", JSON.parse("9007199254740993"), "(real value ends in ...993)");
console.log("5. safe fix: send as string ->", JSON.parse('{"id":"9007199254740993"}').id);

const round = JSON.parse(JSON.stringify({ d: new Date(0) }));
console.log("6. date after round trip:", typeof round.d, round.d);
console.log("7. NaN / undefined:", JSON.stringify({ a: NaN, b: undefined, c: 1 }));
