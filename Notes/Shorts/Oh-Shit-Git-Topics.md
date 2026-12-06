# 💀 Oh Sh*t Git!

## Every Git Mistake You'll Eventually Make (and How to Fix It)

**Goal:** Learn Git by recovering from real mistakes developers make every day.

Unlike traditional Git tutorials, this series is entirely problem-driven.

Every episode follows:

**😱 Mistake → 🤔 Why It Happened → 🛠️ Recovery → ✅ Prevention**

---

| **#** | **YouTube Short Title** | **The Panic (What Happened)** | **The Lifesaver (How to Fix It)** |
| --- | --- | --- | --- |
| **1** | **I'm Stuck in a Text Editor!** | Typed `git commit`, got trapped in Vim, can't type or exit. | `Esc` then `:qa!` (and set VS Code as default editor). |
| **2** | **I Committed to the Wrong Branch!** | Made a commit on `main` instead of your feature branch. | `git branch new-feat`, `git reset --hard HEAD~1`, `git checkout new-feat`. |
| **3** | **I Made a Typo / Forgot a File!** | Just committed, but missed a file or messed up the message. | Add the file, then `git commit --amend`. |
| **4** | **I Need to Undo My Last Commit!** | Committed garbage locally and want a do-over. | `git reset --soft HEAD~1` (keeps changes) or `--hard` (nukes them). |
| **5** | **I Need to Undo a Public Commit!** | Pushed bad code to GitHub and everyone can see it. | `git revert <commit-hash>` (Never reset pushed code). |
| **6** | **I Accidentally Trashed My Changes!** | Deleted lines of code you actually needed. | `git restore <file>` (or `git checkout -- <file>`). |
| **7** | **My Code Disappeared! (Stash)** | Used `git stash` and don't know how to get it back. | `git stash pop` (and `git stash list` to find lost ones). |
| **8** | **Git Says "Detached HEAD"?!** | Checked out an old commit, now Git is yelling at you. | `git checkout -b <new-branch-name>` to escape limbo safely. |
| **9** | **I Pulled and Everything Broke!** | Merge conflicts everywhere with `<<<<<< HEAD`. | Don't panic. Read the markers, keep the right code, delete the symbols. |
| **10** | **I Want to Cancel This Merge/Rebase!** | Got 500 conflicts and just want to go back in time. | `git merge --abort` or `git rebase --abort`. |
| **11** | **Git is Ignoring My .gitignore!** | Put `.env` in `.gitignore`, but Git still tracks it. | `git rm -r --cached <file>` (It clears the tracking cache). |
| **12** | **I Force Pushed and Lost Everything!** | Overwrote history on GitHub by accident. | Look up the old state in `git reflog`, then reset to it. |
| **13** | **I'm Terrified to Force Push!** | Need to update a PR but worried about deleting a teammate's work. | `git push --force-with-lease` (Fails if they pushed something new). |
| **14** | **I Deleted an Important Branch!** | Accidentally deleted a local branch with unmerged work. | Find the hash in `git reflog` and run `git checkout -b <branch> <hash>`. |
| **15** | **My PR Has 50 Tiny Commits...** | "fix up", "typo", "fix again" is embarrassing your PR. | `git rebase -i` to squash them into one clean commit. |
| **16** | **Merge vs Rebase Finally Makes Sense** | You don't know which button to click on GitHub. | Rebase for clean personal history; Merge for team history. |
| **17** | **I Merged the Wrong Branch!** | Merged a broken feature into `main`. | `git revert -m 1 <merge-commit-hash>`. |
| **18** | **I Pushed a Password to GitHub!** | AWS keys are public. (Changing the file isn't enough!) | Use `git filter-repo` or BFG Repo Cleaner to scrub history. |
| **19** | **Who Broke Production?!** | Something is broken and nobody knows when it happened. | `git bisect` to binary-search your way to the bad commit. |
| **20** | **Who Wrote This Garbage?! (It Was Me)** | Need to find out who introduced a specific line of bug. | `git blame <file>` (and how to use it without starting a fight). |