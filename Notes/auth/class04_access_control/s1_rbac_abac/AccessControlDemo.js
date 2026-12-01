// Run: node AccessControlDemo.js
// Shows: RBAC role map, ABAC policy function, deny by default, IDOR/ownership check
const rolePerms = {
  viewer: ["doc:read"],
  editor: ["doc:read", "doc:write"],
  admin: ["doc:read", "doc:write", "doc:delete"],
};
const docs = new Map([
  [1, { id: 1, owner: "ana", dept: "hr", locked: false }],
  [2, { id: 2, owner: "bo", dept: "it", locked: true }],
]);

// RBAC: permission comes from the role. Unknown role/permission -> false (deny by default).
const rbac = (user, perm) => (rolePerms[user.role] ?? []).includes(perm);

// ABAC: decide from attributes of user, resource and context. Add rules; never "return true" at the end.
function abac(user, action, doc) {
  if (!doc) return false;
  if (doc.locked && action !== "read") return false; // resource attribute
  if (user.role === "admin") return true;
  if (action === "read") return doc.dept === user.dept; // same department
  if (action === "write") return doc.owner === user.name; // owner only
  return false; // deny by default
}

// Combine: role check first, then object-level check (this prevents IDOR/BOLA).
function getDoc(user, id) {
  const doc = docs.get(id);
  if (!rbac(user, "doc:read") || !abac(user, "read", doc)) return "403/404 denied";
  return `doc ${doc.id}`;
}

const ana = { name: "ana", role: "editor", dept: "hr" };
const bo = { name: "bo", role: "viewer", dept: "it" };
console.log("1. RBAC viewer write:", rbac(bo, "doc:write"));
console.log("2. RBAC editor write:", rbac(ana, "doc:write"));
console.log("3. unknown role:", rbac({ role: "intern" }, "doc:read"));
console.log("4. ABAC ana reads own-dept doc 1:", abac(ana, "read", docs.get(1)));
console.log("5. ABAC ana writes locked doc 2:", abac({ ...ana, dept: "it" }, "write", docs.get(2)));
console.log("6. IDOR: ana requests /docs/2 (not her dept):", getDoc(ana, 2));
console.log("7. ana requests /docs/1:", getDoc(ana, 1));
console.log("8. missing doc:", getDoc(ana, 99));
