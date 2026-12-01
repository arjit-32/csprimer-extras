// PaginationDemo.js - offset pagination breaks when new items arrive between pages; keyset does not.
// Run: node PaginationDemo.js
const items = Array.from({ length: 25 }, (_, i) => ({ id: i + 1 }));
const offsetPage = (offset, limit) => items.slice(offset, offset + limit).map((x) => x.id);
const keysetPage = (after, limit) => items.filter((x) => x.id > after).slice(0, limit).map((x) => x.id);

// Newest-first feed: an insert at the front shifts everything by one.
const feed = () => [...items].sort((a, b) => b.id - a.id);
const offsetFeed = (offset, limit) => feed().slice(offset, offset + limit).map((x) => x.id);

console.log("--- OFFSET (newest first), limit 5 ---");
console.log("page 1:", offsetFeed(0, 5));
items.push({ id: 26 }); // someone inserts while we read
console.log("page 2:", offsetFeed(5, 5), "<- 21 appears again (duplicate)");

console.log("--- KEYSET (oldest first), limit 5 ---");
const p1 = keysetPage(0, 5);
console.log("page 1:", p1);
items.push({ id: 27 });
const p2 = keysetPage(p1[p1.length - 1], 5);
console.log("page 2:", p2, "<- continues at 6, no skip, no duplicate");
console.log("max page size: clamp limit ->", Math.min(Number("1000"), 100));
