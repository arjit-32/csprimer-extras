// Run: node PkceDemo.js
// Shows: PKCE (S256) verifier/challenge, state + nonce, authorize URL, simulated code exchange
// No real provider: a fake "authorization server" object stands in for it.
const crypto = require("node:crypto");
const rand = (n = 32) => crypto.randomBytes(n).toString("base64url");
const sha256 = (s) => crypto.createHash("sha256").update(s).digest("base64url");

// --- Client: start login ---
const verifier = rand(48); // secret, kept in the user's session, sent later on the back channel
const challenge = sha256(verifier); // only the hash goes through the browser
const state = rand(); // CSRF protection for the redirect
const nonce = rand(); // binds the ID token to this login
const url = new URL("https://idp.example/authorize");
url.search = new URLSearchParams({
  response_type: "code", client_id: "my-app", redirect_uri: "https://app.example/callback",
  scope: "openid profile", state, nonce, code_challenge: challenge, code_challenge_method: "S256",
}).toString();
console.log("1. authorize URL:\n  ", url.href);

// --- Fake authorization server ---
const codes = new Map();
function issueCode() { const c = rand(16); codes.set(c, { challenge, nonce }); return c; }
function exchange(code, codeVerifier) { // back channel: POST /token (form-encoded)
  const rec = codes.get(code);
  codes.delete(code); // single use
  if (!rec) throw new Error("invalid_grant (unknown or already used code)");
  if (sha256(codeVerifier) !== rec.challenge) throw new Error("invalid_grant (PKCE mismatch)");
  return { id_token_claims: { sub: "user-123", nonce: rec.nonce, aud: "my-app" } };
}

// --- Callback ---
const code = issueCode();
const back = new URLSearchParams({ code, state }); // what the browser brings back
console.log("2. state matches (else reject):", back.get("state") === state);
try { exchange(issueCode(), "stolen-code-no-verifier"); } catch (e) { console.log("3. attacker without verifier:", e.message); }
const t = exchange(back.get("code"), verifier);
console.log("4. legit exchange ok; nonce matches:", t.id_token_claims.nonce === nonce, "| aud ok:", t.id_token_claims.aud === "my-app");
console.log("5. identify user by sub:", t.id_token_claims.sub, "(not email). Real apps verify the ID token signature via JWKS with a library.");
try { exchange(code, verifier); } catch (e) { console.log("6. code replay:", e.message); }
