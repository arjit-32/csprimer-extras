// Run: node AuthnAuthzDemo.js
// Shows: authentication (who?) vs authorization (allowed?), 401 vs 403, and account lifecycle states
const crypto = require("node:crypto");

// Tiny in-memory "user store" (stand-in for a database). Never store plain passwords in real code.
const users = new Map([["ana", { role: "admin", status: "active" }]]);

// Lifecycle: only these transitions are legal.
const transitions = { pending: ["active"], active: ["disabled", "deleted"], disabled: ["active", "deleted"], deleted: [] };
function moveTo(name, next) {
  const u = users.get(name);
  if (!transitions[u.status].includes(next)) throw new Error(`illegal ${u.status} -> ${next}`);
  u.status = next;
}

// Authentication: prove identity. Failure = 401.
function authenticate(token, sessions) {
  const name = sessions.get(token);
  const user = name && users.get(name);
  return user && user.status === "active" ? { name, ...user } : null;
}
// Authorization: is this identity allowed this action? Failure = 403.
function handle(token, sessions, action) {
  const who = authenticate(token, sessions);
  if (!who) return 401; // unknown caller
  if (action === "delete-user" && who.role !== "admin") return 403; // known, but not allowed
  return 200;
}

const sessions = new Map();
const tokenAna = crypto.randomBytes(16).toString("hex");
sessions.set(tokenAna, "ana");
users.set("bo", { role: "viewer", status: "pending" });
moveTo("bo", "active");
const tokenBo = crypto.randomBytes(16).toString("hex");
sessions.set(tokenBo, "bo");

console.log("1. no token, any action      ->", handle("nope", sessions, "read"), "(401 authn failed)");
console.log("2. bo (viewer) reads          ->", handle(tokenBo, sessions, "read"));
console.log("3. bo (viewer) deletes a user ->", handle(tokenBo, sessions, "delete-user"), "(403 authz failed)");
console.log("4. ana (admin) deletes a user ->", handle(tokenAna, sessions, "delete-user"));
moveTo("bo", "disabled");
console.log("5. bo after being disabled    ->", handle(tokenBo, sessions, "read"), "(old session must stop working)");
try { moveTo("bo", "pending"); } catch (e) { console.log("6. lifecycle guard:", e.message); }
