# Prisma Cheat Sheet

## 1. Setup (Prisma 6 style)
```bash
npm i @prisma/client && npm i -D prisma
npx prisma init --datasource-provider mysql   # creates schema.prisma and .env
# .env: DATABASE_URL="mysql://root:secret@localhost:3306/notes_prisma"
npx prisma migrate dev --name init            # create tables + generate client
```
- **Prisma 7: check docs.** Setup changed: new `prisma-client` generator with an explicit `output`, connection URL in `prisma.config.ts`, and a driver adapter (MySQL: `@prisma/adapter-mariadb`). The files here are Prisma 6 style.

## 2. schema.prisma
```prisma
model User { id Int @id @default(autoincrement())  email String @unique  posts Post[] }
model Post { id Int @id @default(autoincrement())  authorId Int
             author User @relation(fields: [authorId], references: [id]) }
```
- `@id`, `@unique`, `@default(...)`, `@@index([...])`; `?` = nullable; `Post[]` = the "many" side (no column).
- Relation = the FK field (`authorId`) + the object field (`author`).

## 3. Migrations
| Command | Use |
|---|---|
| `prisma migrate dev` | dev: create + apply migration, regenerate client |
| `prisma migrate deploy` | production: apply existing migrations only |
| `prisma migrate reset` | **wipes** the dev database |
| `prisma generate` | rebuild the client after schema edits |
| `prisma studio` | browser data viewer |

## 4. Client
| SQL | Prisma |
|---|---|
| `INSERT` | `create`, `createMany` |
| `SELECT ... LIMIT 1` | `findUnique`, `findFirst` |
| `SELECT` | `findMany({ where, orderBy, take, skip, select, include })` |
| `UPDATE` / upsert | `update`, `updateMany`, `upsert` |
| `DELETE` | `delete`, `deleteMany` |
| `COUNT`, `GROUP BY` | `count`, `aggregate`, `groupBy` |
| `JOIN` | `include: { posts: true }` (separate queries by default) |
| `BEGIN ... COMMIT` | `$transaction([...])` or `$transaction(async (tx) => ...)` |
| raw SQL | `$queryRaw`\`...\`, `$executeRaw`\`...\` |

## Gotchas
- Use one shared `PrismaClient`; call `$disconnect()` on shutdown in scripts.
- Cursor pagination needs `skip: 1` or the cursor row repeats.
- Inside an interactive transaction use `tx`, not `prisma`.
- Duplicate unique value throws error code `P2002`.
- `$use` middleware is deprecated: use client extensions (`$extends`).
