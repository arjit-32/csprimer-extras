# I Need to Undo My Last Commit!

- **Series:** Oh Sh*t Git → Mistake Recovery (#3)
- **Why it matters:** `git reset` has three modes and picking the wrong one either leaves a mess or deletes work.

## Overview
You committed locally and want a do-over because the commit was wrong, too early, or full of junk. `git reset` undoes it, and its mode decides what happens to your changes.

## Diagram
```text
              Branch     Index      Working dir
              (commits)  (staged)   (files)
--soft        moved      kept       kept
--mixed       moved      reset      kept
--hard        moved      reset      reset  <-- changes lost
```
*What each reset mode touches.*

## How It Works
- Git has three areas: working directory, index (staging area), and commit history.
- `git reset <commit>` moves the current branch pointer to that commit.
- `--soft` only moves the branch; changes stay staged.
- `--mixed` (default) also unstages; changes stay in your files.
- `--hard` also resets index and working directory; uncommitted work is lost.

## Example
```bash
git reset --soft HEAD~1    # undo commit, keep changes staged
git reset HEAD~1           # undo commit, keep changes unstaged (mixed)
git reset --hard HEAD~1    # undo commit AND delete the changes
```
- `HEAD~1` means the commit before the current one.
- Use `--soft` when you just want to recommit differently.
- After `--hard`, the committed work is still recoverable via `git reflog` for a while (`git reset --hard HEAD@{1}`).

## Watch Out
- `--hard` destroys uncommitted work for good. Check `git status` first.
- Only for unpushed commits. For pushed ones, use `git revert` (see short 4).
- Prevention: default to `--soft`, and commit small and often.

## Key Takeaways
- Reset always moves the branch back. The mode decides what happens to your changes.
- Soft keeps changes staged, mixed (default) keeps them unstaged, hard deletes them.
- Unsure? Use `--soft`. If you used `--hard` by mistake, `git reflog` can still get the commit back.

## Remember
Soft keeps staged, mixed keeps unstaged, hard deletes.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Pro Git book: "Reset Demystified" (three-areas diagrams; check the book's license before reuse)](https://git-scm.com/book/en/v2/Git-Tools-Reset-Demystified) · credit: Scott Chacon & Ben Straub, Pro Git
- [Atlassian: git reset (mode comparison)](https://www.atlassian.com/git/tutorials/undoing-changes/git-reset) · credit: Atlassian
