# Authentication Worked. Authorization Didn't.

- **Series:** Dev Nightmares → Phase 8 — Backend Security (#76)
- **Why it matters:** Knowing who a user is doesn't tell you what they're allowed to do; mixing them up causes serious breaches.

## Overview
Authentication proves who a user is; authorization decides what they may do. A valid login says nothing about permissions, and mixing the two causes serious breaches.

## How It Works
- Misconception: the user is logged in, so the request is safe.
- Authn answers "who are you?"; authz answers "what are you allowed to do?"
- Every protected action needs a server-side check: roles, ownership of the record, token scopes. Hiding a UI button is not security.
- Failed authn returns 401 (really "unauthenticated"); authenticated but not permitted returns 403.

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
No user gives 401, wrong role gives 403, and only admins reach `deleteUser`.

## Watch Out
- An endpoint behind login middleware but with no role check lets any signed-in user do admin actions.
- 401 is named "Unauthorized" but means unauthenticated.

## Remember
Logged in is not the same as allowed.

## Script Overview
- **Hook:** "The user is logged in, but that doesn't mean they're allowed."
  - Show: Face-to-camera, then a text overlay: "Logged in != allowed".
- **Point 1:** "Authentication is who you are; authorization is what you can do."
  - Show: Text overlay with two lines: Authn = who, Authz = what.
- **Point 2:** "A delete route with only a login check lets any user call it."
  - Show: Code editor showing `app.delete('/users/:id', requireLogin, deleteUser)`.
- **Point 3:** "401 means not logged in; 403 means logged in but forbidden."
  - Show: Text overlay of the two status codes with one-line meanings.
- **Example:** "A `requireRole('admin')` middleware guarding a DELETE route."
  - Show: The code block in Example; highlight the 401 and 403 lines.
- **Takeaway:** "Logged in is not the same as allowed."
  - Show: Face-to-camera with the Remember line as a text overlay.
