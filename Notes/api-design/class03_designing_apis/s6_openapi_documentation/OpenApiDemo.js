// OpenApiDemo.js - load openapi.json, list operations, validate a request body with a tiny checker.
// (Only handles type/required/enum: real projects use a full JSON Schema validator.)
// Run: node OpenApiDemo.js
const spec = require("./openapi.json");

console.log("--- operations ---");
for (const [path, item] of Object.entries(spec.paths))
  for (const [method, op] of Object.entries(item))
    console.log(`${method.toUpperCase().padEnd(5)} ${path.padEnd(14)} ${op.operationId}  responses: ${Object.keys(op.responses).join(",")}`);

const resolve = (s) => (s.$ref ? s.$ref.slice(2).split("/").reduce((o, k) => o[k], spec) : s);
function validate(schema, value) {
  schema = resolve(schema);
  const errors = [];
  const jsType = (v) => (Array.isArray(v) ? "array" : v === null ? "null" : typeof v);
  if (schema.type === "integer" ? !Number.isInteger(value) : schema.type && jsType(value) !== schema.type)
    return [`expected ${schema.type}, got ${jsType(value)}`];
  if (schema.enum && !schema.enum.includes(value)) errors.push(`must be one of ${schema.enum}`);
  if (schema.type === "object") {
    for (const k of schema.required || []) if (!(k in value)) errors.push(`${k}: required`);
    for (const [k, sub] of Object.entries(schema.properties || {}))
      if (k in value) validate(sub, value[k]).forEach((e) => errors.push(`${k}: ${e}`));
  }
  return errors;
}
const schema = spec.paths["/drinks"].post.requestBody.content["application/json"].schema;
console.log("--- validate POST /drinks body ---");
for (const body of [{ name: "latte", price: 4.5, size: "M" }, { name: "latte" }, { name: 5, price: "x", size: "XL" }])
  console.log(JSON.stringify(body), "->", validate(schema, body).join("; ") || "valid");
