# I Want to Cancel This Merge/Rebase!

- **Series:** Oh Sh*t Git → Mistake Recovery (#8)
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

## Key Takeaways
- Merge and rebase can always be cancelled mid-way with `--abort`.
- `git status` tells you which operation is running and what to do next.
- Start from a clean tree, so there's something clean to come back to.

## Remember
`git status` tells you what's in progress, `--abort` takes you back.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Interactive: Git-School visualizer (draw the commit graph before and after)](https://git-school.github.io/visualizing-git/) · credit: Git-School
- [Git docs: gitmergeconflicts (no diagram; text for on-screen quotes)](https://kernel.org/pub/software/scm/git/docs/gitmergeconflicts.html) · credit: Git project
