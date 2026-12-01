// Run: node EventEmitterDemo.js
// Shows: on / once / off, synchronous emit order, and the 'error' event rule
const EventEmitter = require("node:events");

class ChatRoom extends EventEmitter {}
const room = new ChatRoom();

room.on("join", (name) => console.log("1. listener A:", name, "joined"));
room.on("join", (name) => console.log("2. listener B:", name, "joined"));
room.once("join", () => console.log("3. once-listener (runs only the first time)"));

console.log("emit #1 returned:", room.emit("join", "Arjit"));
console.log("emit #2 returned:", room.emit("join", "Sam"));
console.log("4. emit with no listeners returned:", room.emit("leave"));

console.log("5. before emit: sync order check");
room.emit("join", "Lee");
console.log("6. after emit: listeners already ran (emit is synchronous)");

// Without an 'error' listener, emit("error") would throw and crash the process.
try {
  room.emit("error", new Error("boom"));
} catch (e) {
  console.log("7. no error listener -> emit threw:", e.message);
}
room.on("error", (e) => console.log("8. handled error event:", e.message));
room.emit("error", new Error("boom again"));
