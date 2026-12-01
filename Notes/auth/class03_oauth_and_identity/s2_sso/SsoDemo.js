// Run: node SsoDemo.js
// Shows: SSO idea: one IdP login, signed assertions for several apps, audience/expiry checks
// Simplified HMAC "assertion" for teaching; real SSO uses OIDC ID tokens or SAML with asymmetric keys.
const crypto = require("node:crypto");

class IdP {
  #key = crypto.randomBytes(32);
  #sessions = new Set();
  login(user) { const s = crypto.randomBytes(8).toString("hex"); this.#sessions.add(s); return s; } // password/MFA happen once, here
  assertionFor(idpSession, audience, user) {
    if (!this.#sessions.has(idpSession)) return null; // not signed in at the IdP -> must log in
    const body = Buffer.from(JSON.stringify({ sub: user, aud: audience, exp: Date.now() + 60000 })).toString("base64url");
    return `${body}.${crypto.createHmac("sha256", this.#key).update(body).digest("base64url")}`;
  }
  verify(token, expectedAudience) { // apps would use the IdP's public key; shared key keeps the demo short
    const [body, sig] = token.split(".");
    const good = crypto.createHmac("sha256", this.#key).update(body).digest("base64url");
    if (sig !== good) return "bad signature";
    const c = JSON.parse(Buffer.from(body, "base64url"));
    if (c.aud !== expectedAudience) return "wrong audience (token meant for another app)";
    if (c.exp < Date.now()) return "expired";
    return `welcome ${c.sub}`;
  }
}
const idp = new IdP();
const session = idp.login("ana");
console.log("1. user logs in once at the IdP");
const forMail = idp.assertionFor(session, "mail-app", "ana");
const forWiki = idp.assertionFor(session, "wiki-app", "ana");
console.log("2. mail-app:", idp.verify(forMail, "mail-app"));
console.log("3. wiki-app (no new password):", idp.verify(forWiki, "wiki-app"));
console.log("4. mail token replayed to wiki:", idp.verify(forMail, "wiki-app"));
console.log("5. no IdP session:", idp.assertionFor("nope", "mail-app", "ana") ?? "redirect to IdP login");
