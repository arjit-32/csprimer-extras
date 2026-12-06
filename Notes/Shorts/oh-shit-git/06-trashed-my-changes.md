# I Accidentally Trashed My Changes!

- **Series:** Oh Sh*t Git → Mistake Recovery (#6)
- **Why it matters:** `git restore` is the right tool to undo edits, but it is destructive. Knowing which direction it goes prevents real data loss.

## Overview
There are two versions of this panic with opposite fixes. A: you messed up or deleted a file and want the committed version back. B: you deleted lines you wanted to keep and never committed them.

## How It Works
- Git only tracks what you add or commit. Edits never staged or committed exist nowhere in Git.
- `git restore <file>` copies the file from the index (or HEAD) over your working copy, with no confirmation and no undo.
- So it fixes A, but for B it can't help: it would only throw away more uncommitted edits.

## Example
```bash
git restore <file>                 # discard unstaged edits (or bring back a deleted file)
git restore --source=HEAD <file>   # also discard staged edits
git restore --staged <file>        # just unstage, keep the edits
git checkout -- <file>             # older equivalent of restore
```
- Case B: use editor undo history, local history (VS Code Timeline), or a backup. If you ever `git add`ed the file, `git fsck --lost-found` can sometimes find the blob. If you committed, use `git reflog`.

## Watch Out
- `git restore .` discards everything unstaged in the current directory.
- Prevention: commit or stash often (WIP commits can be squashed later), and check `git diff` before restoring.

## Remember
`git restore` brings back the committed version and destroys your uncommitted edits. There is no undo.

## Script Overview
- **Hook:** "You ran git restore and your edits are gone. Can Git get them back?"
  - Show: Face-to-camera with a terminal showing a clean git status.
- **Point 1:** "Git only tracks what you add or commit. Unsaved edits exist nowhere in Git."
  - Show: Text overlay: edit, add, commit, with the first stage marked 'not in Git'.
- **Point 2:** "Restore copies the committed version over your file, with no undo."
  - Show: Terminal: git restore file, then the edits vanishing from the editor.
- **Point 3:** "Deleted something you never committed? Try your editor's local history."
  - Show: VS Code Timeline panel showing old versions.
- **Example:** "Restore fixes a messed-up file, but not lines you never committed."
  - Show: Code block from Example, case A versus case B side by side.
- **Takeaway:** "Restore brings back the committed version and destroys your edits. No undo."
  - Show: Text overlay: commit or stash often.
