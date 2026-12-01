// Run: mongosh --file crud.mongosh.js   (needs a running mongod)
const db2 = db.getSiblingDB("notes_demo");
db2.dropDatabase();
const users = db2.users;

users.insertMany([
  { name: "Asha", age: 25, tags: ["dev"] },
  { name: "Bob", age: 30, tags: [] },
  { name: "Jay", age: 17, tags: ["dev", "ops"] },
]);

print("adults, names only, oldest first:");
printjson(users.find({ age: { $gte: 18 } }, { name: 1, _id: 0 }).sort({ age: -1 }).toArray());

print("OR + regex:");
printjson(users.find({ $or: [{ age: { $lt: 18 } }, { name: /^B/ }] }, { name: 1, _id: 0 }).toArray());

const r = users.updateOne({ name: "Asha" }, { $set: { age: 26 }, $push: { tags: "lead" } });
print("matched:", r.matchedCount, "modified:", r.modifiedCount);
printjson(users.findOne({ name: "Asha" }, { _id: 0 }));

// Second argument must use operators; this would throw:
// users.updateOne({ name: "Bob" }, { age: 31 })

const d = users.deleteMany({ age: { $lt: 18 } });
print("deleted:", d.deletedCount, "| left:", users.countDocuments());

db2.dropDatabase();
