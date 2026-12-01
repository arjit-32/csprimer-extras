# Least Privilege, RBAC and ABAC

## 1. Least Privilege
- Give each user, service and token only what it needs, for as long as it needs it.
- **Deny by default**: no matching rule means no access.
- Roles or scopes inside a JWT stay stale until expiry, so keep tokens short-lived for sensitive systems.

## 2. RBAC vs ABAC
| | RBAC | ABAC |
| :--- | :--- | :--- |
| Decides by | Role (`admin`, `editor`) | Attributes of user, resource, context |
| Simple? | Yes | More flexible, more complex |
| Weakness | Role explosion | Policies harder to audit |

Most apps combine them: RBAC for coarse access, ABAC for fine rules.

```js
const rbac = (user, perm) => (rolePerms[user.role] ?? []).includes(perm);
```

## 3. IDOR / BOLA (most common bug)
- `GET /docs/2` returns doc 2 to anyone who guesses the id? That is broken object-level authorization.
- Always check **ownership or attributes** of the specific object, not just the role.
- The role must come from trusted server data, never from the request body.

## 4. Gotchas
- Check on the server, on every request, in one shared place (middleware/policy function).
- Return 403 (or 404 to hide existence).

Demo: `node AccessControlDemo.js`
