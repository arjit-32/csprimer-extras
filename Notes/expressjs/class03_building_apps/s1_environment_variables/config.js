// Validate env once, export a typed config object (pure: easy to test).
const { z } = require("zod");

const schema = z.object({
  NODE_ENV: z.enum(["development", "test", "production"]).default("development"),
  PORT: z.coerce.number().int().positive().default(3000),
  API_KEY: z.string().min(1).default("dev-only-key"),
});

function loadConfig(env = process.env) {
  const result = schema.safeParse(env);
  if (!result.success) {
    const msg = result.error.issues.map((i) => `${i.path.join(".")}: ${i.message}`).join("; ");
    throw new Error("Invalid environment: " + msg);
  }
  return result.data;
}

module.exports = { loadConfig };
