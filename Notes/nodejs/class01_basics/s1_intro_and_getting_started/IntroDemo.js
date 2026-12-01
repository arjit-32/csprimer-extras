// Run: node IntroDemo.js
// Shows: runtime info, process basics, and "process stays alive while work is pending"

console.log("1. Node version :", process.version);
console.log("2. V8 version   :", process.versions.v8);
console.log("3. libuv version:", process.versions.uv);
console.log("4. argv[2..]    :", process.argv.slice(2)); // try: node IntroDemo.js a b
console.log("5. NODE_ENV     :", process.env.NODE_ENV ?? "(not set)");
console.log("6. Each file is a module, so 'this' is module.exports:", this === module.exports);

const timer = setInterval(() => console.log("   tick: loop is alive (pending timer)"), 100);

setTimeout(() => {
  clearInterval(timer); // no more pending work -> Node exits by itself
  console.log("7. timer cleared, nothing left, process will exit");
}, 350);

process.on("exit", (code) => console.log("8. exit event, code =", code));
