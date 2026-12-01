# Password Handling

## 1. Rules
- Never store plain text, and never use MD5/SHA-256 alone (too fast to brute-force).
- Use a **slow, salted** hash: argon2id (first choice), scrypt, or bcrypt.
- Salt: random, unique per user, not secret. Pepper (optional): secret kept outside the database.

| Algorithm | OWASP minimum |
| :--- | :--- |
| argon2id | 19 MiB memory, t=2, p=1 |
| scrypt | N=2^17, r=8, p=1 |
| bcrypt | cost >= 10, input limited to 72 bytes |

## 2. Hash and Verify (built-in scrypt)
```js
const salt = crypto.randomBytes(16);
const key = await scrypt(password, salt, 64, { N: 2 ** 17, r: 8, p: 1, maxmem: 256 * 1024 * 1024 });
// verify: recompute with the stored salt, then
crypto.timingSafeEqual(actual, expected);
```

## 3. Login Gotchas
- Return one generic message (`Invalid credentials`) for unknown user and wrong password. Different messages leak which emails exist.
- Do the same hashing work for unknown users too, so response time does not leak it.
- Compare with `timingSafeEqual`, not `===`.
- Policy (NIST 800-63B): allow long passphrases, check against breached lists, no forced rotation or composition rules.
- Add rate limiting / lockout against brute force.

Demo: `node PasswordDemo.js`
