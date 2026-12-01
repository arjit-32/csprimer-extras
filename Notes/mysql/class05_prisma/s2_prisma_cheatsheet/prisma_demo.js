// Prisma Client cheat sheet. Needs a MySQL server + `npm i`, `npx prisma migrate dev`.
// NOT executed in the notes environment (syntax only: node --check prisma_demo.js).
import { PrismaClient, Prisma } from "@prisma/client";

const prisma = new PrismaClient(); // one instance per app

async function main() {
  // Create (with a nested relation)
  const user = await prisma.user.create({
    data: { email: "asha@x.com", name: "Asha", posts: { create: [{ title: "Hello" }] } },
  });

  // Read
  const one  = await prisma.user.findUnique({ where: { email: "asha@x.com" } });
  const list = await prisma.user.findMany({
    where: { name: { contains: "A" } },
    orderBy: { createdAt: "desc" },
    take: 10,
    include: { posts: true },          // relations are NOT loaded unless asked
  });

  // Cursor pagination: skip the cursor row itself
  const page2 = await prisma.user.findMany({ take: 10, skip: 1, cursor: { id: user.id }, orderBy: { id: "asc" } });

  // Update / upsert / delete
  await prisma.user.update({ where: { id: user.id }, data: { name: "Asha S" } });
  await prisma.user.upsert({
    where: { email: "ben@x.com" },
    update: {},
    create: { email: "ben@x.com", name: "Ben" },
  });
  await prisma.post.deleteMany({ where: { isPublic: false } });

  // Aggregate
  const total = await prisma.post.count({ where: { authorId: user.id } });

  // Transactions: batch (all or nothing)...
  await prisma.$transaction([
    prisma.user.create({ data: { email: "c@x.com" } }),
    prisma.post.create({ data: { title: "T", authorId: user.id } }),
  ]);
  // ...or interactive (use `tx`, not `prisma`, inside)
  await prisma.$transaction(async (tx) => {
    const u = await tx.user.findUniqueOrThrow({ where: { id: user.id } });
    await tx.post.create({ data: { title: "From tx", authorId: u.id } });
  });

  // Raw SQL escape hatch (tagged template = parameterized)
  const rows = await prisma.$queryRaw`SELECT id, name FROM User WHERE id = ${user.id}`;

  console.log({ one, list, page2, total, rows });
}

main()
  .catch((e) => {
    // P2002 = unique constraint violation
    if (e instanceof Prisma.PrismaClientKnownRequestError && e.code === "P2002") {
      console.error("Duplicate value for", e.meta?.target);
    } else {
      console.error(e);
    }
    process.exitCode = 1;
  })
  .finally(() => prisma.$disconnect());
