# Mongoose

## 1. What It Is
- ODM for Node: adds **schemas**, **validation**, **hooks**, **populate** on top of the MongoDB driver.
- Mongoose 8: everything returns promises. Use `async/await`, no callbacks.
- `Schema` describes shape; `Model` (`mongoose.model("User", schema)`) is the collection interface.

```js
await mongoose.connect("mongodb://127.0.0.1:27017/mydb");
const User = mongoose.model("User", new mongoose.Schema({
  name: { type: String, required: true, minlength: 3 },
  email: { type: String, unique: true },
  age: { type: Number, min: 0 },
}, { timestamps: true }));
```

## 2. CRUD
`User.create({..})`, `User.find()`, `findById(id)`, `updateOne`, `findOneAndUpdate(f, u, { new: true })`, `deleteOne`.

## 3. Populate
Replace a stored `_id` with the real document (an extra query, like a join).
```js
const Post = mongoose.model("Post", new mongoose.Schema({
  title: String, author: { type: mongoose.Schema.Types.ObjectId, ref: "User" } }));
await Post.find().populate("author", "name");
```

## 4. lean()
`.lean()` returns plain objects (no getters/`save()`), faster and lighter. Use for read-only responses.

## 5. Gotchas
- `unique: true` is an **index**, not a validator: duplicates throw error code `11000`, not `ValidationError`.
- Validators run on `save/create`, **not** on `updateOne`/`findOneAndUpdate` unless `{ runValidators: true }`.
- Fields not in the schema are silently dropped (`strict` mode).
- `aggregate()` does not cast: pass `new mongoose.Types.ObjectId(id)`, not a string.
- Close the connection (`mongoose.disconnect()`) or the script hangs.

Demo: `npm install` then `node MongooseDemo.js` (needs mongod)
