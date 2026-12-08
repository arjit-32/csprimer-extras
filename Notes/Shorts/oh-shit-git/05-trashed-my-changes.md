# I Accidentally Trashed My Changes!

- **Series:** Oh Sh*t Git → Mistake Recovery (#5)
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
git restore --source=HEAD --staged --worktree <file>   # discard staged and unstaged edits
git restore --staged <file>        # just unstage, keep the edits
git checkout -- <file>             # older equivalent of restore
```
- Case B: use editor undo history, local history (VS Code Timeline), or a backup. If you ever `git add`ed the file, `git fsck --lost-found` can sometimes find the blob. If you committed, use `git reflog`.

## Watch Out
- `git restore .` discards everything unstaged in the current directory.
- Prevention: commit or stash often (WIP commits can be squashed later), and check `git diff` before restoring.

## Key Takeaways
- Git can only restore what you staged or committed. Unsaved-to-Git edits are not in Git.
- `git restore <file>` has no undo. Check `git diff` before you run it.
- Committed it and lost it? `git reflog` is your safety net.

## Remember
`git restore` brings back the committed version and destroys your uncommitted edits. There is no undo.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Atlassian: git reflog (for the committed-and-lost case)](https://www.atlassian.com/git/tutorials/rewriting-history/git-reflog) · credit: Atlassian
