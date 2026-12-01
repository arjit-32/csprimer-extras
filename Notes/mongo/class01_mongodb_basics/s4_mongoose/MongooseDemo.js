// Run: npm install && node MongooseDemo.js   (needs mongod on 127.0.0.1:27017)
const mongoose = require("mongoose");

const User = mongoose.model("User", new mongoose.Schema({
  name: { type: String, required: true, minlength: 3 },
  email: { type: String, unique: true },
  age: { type: Number, min: 0 },
}, { timestamps: true }));

const Post = mongoose.model("Post", new mongoose.Schema({
  title: String,
  author: { type: mongoose.Schema.Types.ObjectId, ref: "User" },
}));

async function main() {
  await mongoose.connect("mongodb://127.0.0.1:27017/notes_demo");
  await mongoose.connection.dropDatabase();
  await User.init(); // build the unique index before testing duplicates

  const asha = await User.create({ name: "Asha", email: "a@x.com", age: 25 });
  await Post.create({ title: "Hello", author: asha._id });

  // Validation error
  try { await User.create({ name: "Al" }); }
  catch (e) { console.log("validation:", e.name, Object.keys(e.errors)); }

  // Duplicate key is NOT a ValidationError
  try { await User.create({ name: "Asha2", email: "a@x.com" }); }
  catch (e) { console.log("duplicate code:", e.code); }

  // Update validators are opt-in
  try { await User.updateOne({ _id: asha._id }, { age: -5 }, { runValidators: true }); }
  catch (e) { console.log("update validation:", e.name); }

  // populate + lean
  const posts = await Post.find().populate("author", "name").lean();
  console.log(posts[0].title, "by", posts[0].author.name);
}

main()
  .catch(console.error)
  .finally(() => mongoose.disconnect());
