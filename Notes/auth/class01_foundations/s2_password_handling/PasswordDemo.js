// Run: node PasswordDemo.js
// Shows: salted scrypt hashing, constant-time compare, generic login error
// Built-in scrypt is fine; argon2id (library) is the usual first choice in production.
const crypto = require("node:crypto");
const { promisify } = require("node:util");
const scrypt = promisify(crypto.scrypt);

// OWASP minimum for scrypt: N=2^17, r=8, p=1 (needs maxmem above the 32 MB default).
const P = { N: 2 ** 17, r: 8, p: 1, maxmem: 256 * 1024 * 1024 };

async function hashPassword(password) {
  const salt = crypto.randomBytes(16); // unique per user, not secret
  const key = await scrypt(password, salt, 64, P);
  return `${salt.toString("hex")}:${key.toString("hex")}`;
}
async function verifyPassword(password, stored) {
  const [saltHex, keyHex] = stored.split(":");
  const expected = Buffer.from(keyHex, "hex");
  const actual = await scrypt(password, Buffer.from(saltHex, "hex"), expected.length, P);
  return crypto.timingSafeEqual(actual, expected); // not ===, avoids timing leaks
}

const db = new Map(); // email -> stored hash

async function login(email, password) {
  // Same hash work + same message whether the user exists or not.
  const stored = db.get(email) ?? (await dummyHash);
  const ok = await verifyPassword(password, stored);
  return db.has(email) && ok ? "OK" : "Invalid credentials";
}
let dummyHash;

(async () => {
  dummyHash = hashPassword(crypto.randomBytes(12).toString("hex"));
  const pw = "correct horse battery staple"; // long passphrase beats complexity rules
  db.set("a@example.com", await hashPassword(pw));
  const again = await hashPassword(pw);

  console.log("1. stored value (salt:hash):", db.get("a@example.com").slice(0, 40) + "...");
  console.log("2. same password, new salt -> different hash:", db.get("a@example.com") !== again);
  console.log("3. right password:", await login("a@example.com", pw));
  console.log("4. wrong password:", await login("a@example.com", "guess"));
  console.log("5. unknown user:  ", await login("nobody@example.com", pw));
})();
