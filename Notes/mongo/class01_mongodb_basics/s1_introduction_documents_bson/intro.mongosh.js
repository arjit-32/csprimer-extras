// Run: mongosh --file intro.mongosh.js   (needs a running mongod)
const d = db.getSiblingDB("notes_demo");
d.dropDatabase();

// Collection is created on first insert; no schema needed.
const { insertedId } = d.people.insertOne({ name: "Asha", tags: ["a"], address: { city: "Pune" } });
d.people.insertOne({ name: "Ravi", age: 30 }); // different shape: fine

print("generated _id:", insertedId);
print("type:", typeof insertedId, "| created at:", insertedId.getTimestamp());

// BSON types are real: Date is a Date, not a string.
d.people.insertOne({ name: "Meena", joined: new Date(), score: NumberInt(5) });
printjson(d.people.find().toArray());

d.dropDatabase();
