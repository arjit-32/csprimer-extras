# Authentication Worked. Authorization Didn't.

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#76)
- **Why it matters:** Knowing who a user is doesn't tell you what they're allowed to do; mixing them up causes serious breaches.

## Overview
Authentication proves who a user is; authorization decides what they may do. A valid login says nothing about permissions, and mixing the two causes serious breaches.

## How It Works
- Authn answers "who are you?"; authz answers "what are you allowed to do?"
- Every protected action needs a server-side check: role, ownership of the record, token scopes. Hiding a UI button is not security.
- Not authenticated returns 401; authenticated but not permitted returns 403.

## Example
```js
function requireRole(role) {
  return (req, res, next) => {
    if (!req.user) return res.sendStatus(401);
    if (req.user.role !== role) return res.sendStatus(403);
    next();
  };
}
app.delete('/users/:id', requireRole('admin'), deleteUser);
```
- No user gives 401, wrong role gives 403, and only admins reach `deleteUser`.

## Watch Out
- An endpoint behind login middleware but with no role check lets any signed-in user do admin actions.
- 401 is named "Unauthorized" but means unauthenticated.

## Key Takeaways
- Authentication is identity; authorization is permission.
- Check permissions on the server for every action.
- 401 means who are you, 403 means not allowed.

## Remember
Logged in is not the same as allowed.
