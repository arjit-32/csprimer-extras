# MongoDB Notes

Very short notes with one demo per topic. Each topic folder has a `NOTES.md` and a demo file. They complement the longer `mongo-*.md` articles in this folder.

## Roadmap

| Class | Module | Topics |
| :--- | :--- | :--- |
| **01** | `class01_mongodb_basics` | Documents & BSON, CRUD & Queries, Data Modelling & Indexes, Mongoose |

## Setup & Run

**The demos are UNRUN.** No MongoDB server or `npm install` was available when writing them (only `node --check` syntax checks). Expect to fix small things on first run.

```bash
# Start MongoDB (needs Docker)
docker run -d --name mongo -p 27017:27017 mongo:7

# s1-s3: need mongosh + mongod (run each .mongosh.js with --file)
mongosh --file class01_mongodb_basics/s2_crud_and_queries/crud.mongosh.js


# s4: needs npm install + running mongod
cd class01_mongodb_basics/s4_mongoose && npm install && node MongooseDemo.js
```

| Topic | Demo | Needs |
| :--- | :--- | :--- |
| s1 | `intro.mongosh.js` | mongosh + mongod |
| s2 | `crud.mongosh.js` | mongosh + mongod |
| s3 | `modelling.mongosh.js` | mongosh + mongod |
| s4 | `MongooseDemo.js` | Node 18+, `npm install`, mongod |

Run the `.mongosh.js` demos with `mongosh --file <demo>`. Demos use throwaway databases (`notes_demo`) and drop them at the end.
