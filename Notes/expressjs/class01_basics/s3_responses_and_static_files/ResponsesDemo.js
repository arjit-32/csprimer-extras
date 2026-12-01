// Run: npm install, then node ResponsesDemo.js
//   curl -i localhost:3000/json       curl -i localhost:3000/created
//   curl -i localhost:3000/old        (302 to /json)
//   curl localhost:3000/static/hello.txt   (served from ./public)
//   curl localhost:3000/page
const express = require("express");
const path = require("path");
const fs = require("fs");
const app = express();

// Create a tiny public folder so the demo is self-contained
const pub = path.join(__dirname, "public");
fs.mkdirSync(pub, { recursive: true });
fs.writeFileSync(path.join(pub, "hello.txt"), "Hello static\n");
fs.writeFileSync(path.join(pub, "page.html"), "<h1>Static page</h1>");

app.use("/static", express.static(pub));

app.get("/json", (req, res) => res.json({ ok: true }));
app.get("/created", (req, res) => res.status(201).set("X-Demo", "yes").json({ id: 1 }));
app.get("/old", (req, res) => res.redirect("/json"));
app.get("/page", (req, res) => res.sendFile(path.join(pub, "page.html"))); // fixed path, no user input
app.get("/empty", (req, res) => res.sendStatus(204));

app.listen(3000, () => console.log("http://localhost:3000"));
