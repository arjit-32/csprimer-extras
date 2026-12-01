// Run: node ErrorHandlingDemo.js
// Shows: 3 error styles, try/catch missing a callback error, unhandledRejection hook
const fs = require("node:fs");

// 1. error-first callback
fs.readFile("missing.txt", (err) => {
  console.log("1. callback style:", err.code);

  // 2. promise style
  fs.promises.readFile("missing.txt")
    .catch((e) => console.log("2. promise style :", e.code))
    .then(async () => {
      // 3. async/await style
      try { await fs.promises.readFile("missing.txt"); }
      catch (e) { console.log("3. await style   :", e.code); }
      escapes();
    });
});

function escapes() {
  // 4. try/catch does NOT catch an error thrown later in a callback
  process.once("uncaughtException", (e) => {
    console.log("5. uncaughtException hook got:", e.message, "(try/catch never saw it)");
    unhandled();
  });
  try {
    setTimeout(() => { throw new Error("thrown inside timer"); }, 0);
    console.log("4. try block finished with no error caught");
  } catch (e) { console.log("never printed", e); }
}

function unhandled() {
  // 6. unhandled rejection: crashes by default; here we log it instead
  process.once("unhandledRejection", (reason) => {
    console.log("6. unhandledRejection hook got:", reason.message);
    console.log("   (without this hook Node 15+ would crash the process)");
  });
  Promise.reject(new Error("nobody caught me"));
}
