// Service layer: business logic only, no req/res. Unit-testable.
const users = [{ id: 1, name: "Ann", email: "ann@x.com" }];

function list() {
  return users;
}

function create({ name, email }) {
  if (users.some((u) => u.email === email)) {
    const err = new Error("Email already used");
    err.status = 409;
    throw err;
  }
  const user = { id: users.length + 1, name, email };
  users.push(user);
  return user;
}

module.exports = { list, create };
