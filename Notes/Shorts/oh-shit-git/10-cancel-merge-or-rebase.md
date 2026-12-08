# I Want to Cancel This Merge/Rebase!

- **Series:** Oh Sh*t Git → Mistake Recovery (#10)
- **Why it matters:** You can always bail out of a half-done merge or rebase and go back to the state before.

## Overview
You started a merge or rebase, hit dozens of conflicts, and want to go back to before you started. `--abort` does exactly that.

## How It Works
- A merge or rebase is multi-step. On conflict, Git pauses and records state in `.git` (like `MERGE_HEAD` or `.git/rebase-merge/`).
- Rebase replays your commits one by one onto a new base, so conflicts can recur.
- `--abort` reads the saved state and restores the branch and files to how they were before.

## Example
```bash
git merge --abort
git rebase --abort
git cherry-pick --abort
git status    # tells you which operation is in progress
```
- `git status` shows "You have unmerged paths" or "rebase in progress", and the right command.
- Related: `git rebase --skip` drops the current commit, `--continue` carries on after resolving.
- Already finished the rebase and regret it? `git reflog`, then `git reset --hard ORIG_HEAD` or the old hash.

## Watch Out
- `merge --abort` can't always rebuild state if you had uncommitted changes when you started. Commit or stash first.
- Prevention: start with a clean working tree, and merge or rebase small branches often.

## Remember
`git status` tells you what's in progress, `--abort` takes you back.

## Script Overview
- **Hook:** "Dozens of conflicts mid-rebase? You can undo the whole thing with one flag."
  - Show: Terminal showing 'rebase in progress' and conflicted files.
- **Point 1:** "Merges and rebases pause on conflict and save their state inside dot git."
  - Show: Text overlay: MERGE_HEAD and .git/rebase-merge/.
- **Point 2:** "Abort reads that state and puts everything back as it was."
  - Show: Terminal: git rebase --abort followed by a clean git status.
- **Example:** "Git status tells you which operation is running, then you abort it."
  - Show: Code block from Example: status, then the matching abort.
- **Takeaway:** "Git status tells you what's in progress, abort takes you back."
  - Show: Text overlay of the Remember line.
