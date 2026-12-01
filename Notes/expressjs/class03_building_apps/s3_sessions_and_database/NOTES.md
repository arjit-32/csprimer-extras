# Sessions & Database (short)

Deep dives: sessions and auth in `../../../auth/`, SQL in `../../../mysql/`, MongoDB/Mongoose in `../../../mongo/`.

## 1. Sessions in One Minute
- Server stores data per user; browser keeps only a **session ID cookie**.
- `express-session` gives `req.session`; the default memory store is **dev only** (use Redis/DB store in production).

```js
app.use(session({
  secret: process.env.SESSION_SECRET,   // from env, never hard-coded
  resave: false, saveUninitialized: false,
  cookie: { httpOnly: true, sameSite: "lax", secure: process.env.NODE_ENV === "production" },
}));
```
- On login call `req.session.regenerate()` (stops session fixation).
- Logout: `req.session.destroy()` + `res.clearCookie("connect.sid")`. Use POST for both.
- Behind a proxy set `app.set("trust proxy", 1)` or `secure` cookies are never set.
- Cookie sessions need CSRF protection (SameSite helps).

## 2. Database Integration
| Option | Use for |
|---|---|
| Prisma | SQL (MySQL/Postgres), typed client, migrations (articles use Prisma 6 style; v7 changed config) |
| Mongoose | MongoDB, schemas + models |

Pattern: connect once at startup, put queries in a service/repository, handlers stay thin.
```js
await mongoose.connect(process.env.MONGO_URI);           // fail fast if it throws
const user = await prisma.user.create({ data: { name, email } }); // pick fields, don't pass req.body
```

## 3. Gotchas
- Never spread `req.body` into `create` (mass assignment): pick allowed fields.
- Parameterized queries / ORM only, never string-built SQL.
- Hash passwords (bcrypt/argon2), never store plaintext.

Demo: `node SessionDemo.js` (in-memory store, with a repository you can swap for Prisma/Mongoose)
