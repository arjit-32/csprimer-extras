// Pure schemas: testable without Express
const { z } = require("zod");

const createUser = z.object({
  name: z.string().min(2),
  email: z.email(),
  age: z.number().int().min(0).max(120).optional(),
});

const idParam = z.object({ id: z.coerce.number().int().positive() });

module.exports = { createUser, idParam };
