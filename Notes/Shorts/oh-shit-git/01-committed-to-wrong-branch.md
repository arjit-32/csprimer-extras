# I Committed to the Wrong Branch!

- **Series:** Oh Sh*t Git → Mistake Recovery (#1)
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
- If already pushed to `main`, don't reset. Use `git revert` (see short 4).
- Prevention: check `git branch --show-current` before committing, protect `main` on GitHub, and show the branch in your shell prompt.

## Key Takeaways
- A branch is only a pointer. Your commit isn't stuck on `main`; it just needs a second name.
- Order matters: `git branch new-feat` first, then `git reset --hard HEAD~1`. Name it, then move.
- Already pushed? Don't reset. Use `git revert` instead.

## Remember
Branch first to save the commit, then reset `main` back.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [GitKraken: cherry-pick explainer (diagram of one commit copied onto main)](https://www.gitkraken.com/learn/git/cherry-pick) · credit: GitKraken
- [Wizard Zines: "oh shit, wrong branch" comic](https://wizardzines.com/comics/oh-shit-wrong-branch) · credit: Julia Evans / Wizard Zines
