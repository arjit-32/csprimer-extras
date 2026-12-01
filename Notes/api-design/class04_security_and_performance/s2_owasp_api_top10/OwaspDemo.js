// OwaspDemo.js - vulnerable vs fixed endpoints for BOLA and mass assignment (in-memory, no server needed).
// Run: node OwaspDemo.js
const orders = { 1: { id: 1, ownerId: "ann", item: "tea" }, 2: { id: 2, ownerId: "bob", item: "coffee" } };
const users = { ann: { id: "ann", name: "Ann", role: "user" } };

// --- API1 BOLA ---
const getOrderVulnerable = (caller, id) => orders[id] || null; // only checks the order exists
const getOrderFixed = (caller, id) => {
  const o = orders[id];
  return o && o.ownerId === caller ? o : null; // ownership check; null -> respond 404
};
console.log("--- BOLA: ann asks for bob's order 2 ---");
console.log("vulnerable:", getOrderVulnerable("ann", 2));
console.log("fixed:     ", getOrderFixed("ann", 2), "(404)");
console.log("fixed own: ", getOrderFixed("ann", 1));

// --- API3 Mass assignment ---
const evil = { name: "Ann B", role: "admin" }; // attacker adds role
const updateVulnerable = (id, body) => Object.assign(users[id], body);
const ALLOWED = ["name"];
const updateFixed = (id, body) => {
  for (const k of ALLOWED) if (k in body) users[id][k] = body[k];
  return users[id];
};
console.log("--- Mass assignment: PATCH /me {name, role:'admin'} ---");
console.log("fixed:     ", updateFixed("ann", evil));
users.ann.role = "user";
console.log("vulnerable:", updateVulnerable("ann", evil), "<- role escalated");
