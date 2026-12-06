# I Committed to the Wrong Branch!

- **Series:** Oh Sh*t Git → Mistake Recovery (#2)
- **Why it matters:** Committing on `main` instead of a feature branch is easy to do, and fixing it wrong can lose work.

## Overview
You made commits on `main` (or the wrong branch) that belonged on a feature branch. The fix is to give the commits a second name, then move `main` back.

## Diagram
```text
Step 1  git branch new-feat
        A---B---C   <-- main, new-feat

Step 2  git reset --hard HEAD~1
        A---B---C   <-- new-feat
            ^
            main
```
*Name the commit first, then move main back.*

## How It Works
- A branch is just a movable pointer to a commit, and `HEAD` points at the branch you're on.
- A commit moves whichever branch `HEAD` points to. You never switched, so `main` moved.
- A commit isn't "on" a branch permanently. You only need a second pointer to it.

## Example
Commits not pushed yet:
```bash
git branch new-feat        # new pointer at current commit (keeps the work)
git reset --hard HEAD~1    # move main back 1 commit
git switch new-feat        # continue on the right branch
```
- Creating the branch first is the safety: the commit is saved under a name.
- Use `HEAD~N` for N commits, or `origin/main` to match the remote.
- `--hard` also wipes uncommitted changes, so commit or stash them first.
- Alternative: `git switch -c new-feat`, then `git branch -f main origin/main`.

## Watch Out
- If already pushed to `main`, don't reset. Use `git revert` (see #5).
- Prevention: check `git branch --show-current` before committing, protect `main` on GitHub, and show the branch in your shell prompt.

## Remember
Branch first to save the commit, then reset `main` back.

## Script Overview
- **Hook:** "You just committed to main. Does the commit belong there? Here's the fix."
  - Show: Terminal on main showing git log with the stray commit.
- **Point 1:** "A branch is only a pointer, and a commit moves whichever branch you're on."
  - Show: Diagram: Step 1 with main and new-feat pointing at C.
- **Point 2:** "So give the commit a second name before touching main."
  - Show: Terminal: git branch new-feat, then git log showing both labels.
- **Point 3:** "Then reset main back one commit. The work lives on the new branch."
  - Show: Diagram: Step 2 with main back at B.
- **Example:** "Branch, reset hard HEAD tilde 1, switch. Three commands, nothing lost."
  - Show: Code block from Example typed live in the terminal.
- **Takeaway:** "Branch first to save the commit, then reset main back."
  - Show: Text overlay: branch, then reset.
