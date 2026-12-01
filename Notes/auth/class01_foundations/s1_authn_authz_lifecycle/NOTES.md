# AuthN vs AuthZ and the Identity Lifecycle

## 1. Two Different Questions
| | Authentication (AuthN) | Authorization (AuthZ) |
| :--- | :--- | :--- |
| Asks | Who are you? | What may you do? |
| Happens | First | After AuthN, on every request |
| Failure | `401 Unauthorized` | `403 Forbidden` |

## 2. Factors and MFA
- Factors: something you **know** (password), **have** (phone, key), **are** (biometric).
- MFA = factors from **different** categories. Two passwords is not MFA.
- Passkeys (WebAuthn): public-key login, phishing-resistant, no shared secret on the server.
- Sessions and JWTs are not factors. They only remember a login that already happened.

## 3. Identity Lifecycle
- `register -> verify -> active -> disabled -> deleted`, plus password change and recovery.
- Allow only legal transitions; disabling must also kill existing sessions/tokens.

```js
if (!transitions[user.status].includes(next)) throw new Error("illegal transition");
```

## 4. Gotchas
- Never mix up 401 (unknown caller) and 403 (known caller, not allowed).
- Authorize on the **server**, every request. Hiding a button is not a check.
- OAuth alone is authorization; OIDC adds authentication (see class03).

Demo: `node AuthnAuthzDemo.js`
