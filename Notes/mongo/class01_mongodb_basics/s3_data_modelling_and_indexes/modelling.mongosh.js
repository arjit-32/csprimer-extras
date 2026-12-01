// Run: mongosh --file modelling.mongosh.js   (needs a running mongod)
const d = db.getSiblingDB("notes_demo");
d.dropDatabase();

// Reference: orders hold userId
const { insertedId: uid } = d.users.insertOne({ name: "Asha", email: "a@x.com" });
d.orders.insertMany([
  { userId: uid, amount: 40, status: "paid" },
  { userId: uid, amount: 60, status: "paid" },
  { userId: uid, amount: 99, status: "open" },
]);

// Aggregation: total paid per user, joined back with $lookup
printjson(d.orders.aggregate([
  { $match: { status: "paid" } },
  { $group: { _id: "$userId", total: { $sum: "$amount" } } },
  { $lookup: { from: "users", localField: "_id", foreignField: "_id", as: "user" } },
  { $project: { _id: 0, total: 1, name: { $first: "$user.name" } } },
]).toArray());

// Index + explain
const plan = (q) => q.explain("executionStats").executionStats;
let s = plan(d.users.find({ email: "a@x.com" }));
print("no index  docsExamined:", s.totalDocsExamined);
d.users.createIndex({ email: 1 }, { unique: true });
s = plan(d.users.find({ email: "a@x.com" }));
print("with index docsExamined:", s.totalDocsExamined, "keys:", s.totalKeysExamined);

d.dropDatabase();
