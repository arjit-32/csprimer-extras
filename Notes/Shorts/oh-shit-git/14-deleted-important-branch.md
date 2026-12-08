# I Deleted an Important Branch!

- **Series:** Oh Sh*t Git → Mistake Recovery (#14)
- **Why it matters:** Deleting a branch only removes a pointer, so the commits can almost always be recovered.

## Overview
You ran `git branch -D feature` on a branch with unmerged work. Only the label is gone, and the commits can be found again.

## Diagram
```text
Before:    A---B---C   <-- feature

git branch -D feature
After:     A---B---C   (label gone, commits remain until gc)

git reflog  -->  find hash of C
git branch feature <hash>
Restored:  A---B---C   <-- feature
```
*Deleting a branch removes only the label.*

## How It Works
- A branch is a 41-byte pointer to a commit. Deleting it removes the pointer, not the commits.
- `-d` refuses to delete unmerged branches. `-D` forces it without asking.
- Commits stay in the object database until garbage collection removes unreachable ones; reflog entries keep them alive for a while (30 days for unreachable by default).
- Git prints the hash on delete: "Deleted branch feature (was abc1234)."

## Example
```bash
git reflog                           # find the last commit of that branch
git branch feature <hash>            # recreate the branch
git switch -c feature <hash>         # recreate and switch
```
- Look for the last `checkout: moving from feature to ...` or the commit you made on it.
- If you saw the hash in the delete message, use that directly.
- Alternative: `git fsck --lost-found` lists dangling commits.

## Watch Out
- The reflog is local to this clone. If the branch existed on the remote, `git fetch` or `git switch feature` recreates it.
- Prevention: use `-d`, not `-D`, and read the error. Push branches to the remote as a backup.

## Remember
Deleting a branch deletes the label. `git reflog` finds the commits.

## Script Overview
- **Hook:** "You deleted a branch with unmerged work. Is that work gone?"
  - Show: Terminal printing 'Deleted branch feature (was abc1234)'.
- **Point 1:** "A branch is just a pointer. Deleting it removes the label, not the commits."
  - Show: Diagram: Before and After lines.
- **Point 2:** "Reflog remembers where you were, so you can find the last commit."
  - Show: Terminal: git reflog with the hash highlighted.
- **Example:** "Branch feature plus the hash, and the branch is back."
  - Show: Code block from Example, ending in git log on the restored branch.
- **Takeaway:** "Deleting a branch deletes the label. Git reflog finds the commits."
  - Show: Text overlay of the Remember line.
