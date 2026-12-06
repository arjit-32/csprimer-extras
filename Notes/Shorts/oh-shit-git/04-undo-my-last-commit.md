# I Need to Undo My Last Commit!

- **Series:** Oh Sh*t Git → Mistake Recovery (#4)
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
- Only for unpushed commits. For pushed ones, use `git revert` (see #5).
- Prevention: default to `--soft`, and commit small and often.

## Remember
Soft keeps staged, mixed keeps unstaged, hard deletes.

## Script Overview
- **Hook:** "Undo your last commit, but do you keep your changes or lose them?"
  - Show: Face-to-camera holding up three fingers.
- **Point 1:** "Reset moves the branch pointer back. The mode decides what happens to your changes."
  - Show: Diagram: the three-row mode table.
- **Point 2:** "Soft keeps changes staged, mixed keeps them unstaged, hard deletes them."
  - Show: Highlight each row of the diagram in turn.
- **Point 3:** "Hard is the dangerous one, but reflog can often bring commits back."
  - Show: Terminal: git reflog output with HEAD@{1} highlighted.
- **Example:** "Same HEAD tilde 1, three flags, three different outcomes."
  - Show: Code block from Example run with git status after each mode.
- **Takeaway:** "Soft keeps staged, mixed keeps unstaged, hard deletes."
  - Show: Text overlay: soft, mixed, hard.
