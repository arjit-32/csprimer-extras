// Run: node JwtDemo.js
// Shows: header.payload.signature built by hand (HS256), tampering, alg pinning, expiry
// EDUCATIONAL ONLY. In production use a vetted library (jose / jsonwebtoken).
const crypto = require("node:crypto");
const secret = crypto.randomBytes(32); // generated, never hard-coded; keep in env/secret manager

const b64 = (o) => Buffer.from(typeof o === "string" ? o : JSON.stringify(o)).toString("base64url");
const sign = (data) => crypto.createHmac("sha256", secret).update(data).digest("base64url");

function createJwt(claims, ttlSec = 900) {
  const now = Math.floor(Date.now() / 1000);
  const head = b64({ alg: "HS256", typ: "JWT" });
  const body = b64({ ...claims, iat: now, exp: now + ttlSec });
  return `${head}.${body}.${sign(`${head}.${body}`)}`;
}

function verifyJwt(token) {
  const parts = token.split(".");
  if (parts.length !== 3) throw new Error("malformed");
  const [h, p, sig] = parts;
  const header = JSON.parse(Buffer.from(h, "base64url"));
  if (header.alg !== "HS256") throw new Error("alg not allowed"); // pin: never trust the token's own alg ("none"!)
  const good = Buffer.from(sign(`${h}.${p}`));
  const got = Buffer.from(sig);
  if (good.length !== got.length || !crypto.timingSafeEqual(good, got)) throw new Error("bad signature");
  const claims = JSON.parse(Buffer.from(p, "base64url"));
  if (claims.exp <= Date.now() / 1000) throw new Error("expired");
  return claims;
}
const attempt = (label, t) => { try { console.log(label, "OK", verifyJwt(t)); } catch (e) { console.log(label, "REJECTED:", e.message); } };

const token = createJwt({ sub: "user-42", role: "viewer" });
const [h, p] = token.split(".");
console.log("1. token parts:", token.split(".").map((s) => s.length + " chars").join(" . "));
console.log("2. payload is only encoded, anyone can read it:", Buffer.from(p, "base64url").toString());
attempt("3. valid token:    ", token);

const evil = b64({ sub: "user-42", role: "admin", exp: 9999999999 });
attempt("4. tampered payload:", `${h}.${evil}.${token.split(".")[2]}`);
const none = `${b64({ alg: "none", typ: "JWT" })}.${evil}.`;
attempt("5. alg=none attack: ", none);
attempt("6. expired token:  ", createJwt({ sub: "user-42" }, -10));
