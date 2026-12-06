# Git is Ignoring My .gitignore!

- **Series:** Oh Sh*t Git → Mistake Recovery (#11)
- **Why it matters:** `.gitignore` only affects untracked files, so a committed `.env` stays tracked, which can leak secrets.

## Overview
You added `.env` to `.gitignore`, but `git status` still shows changes to it. The file was already tracked, and `.gitignore` doesn't untrack anything.

## Diagram
```text
  .env exists
      |
      v
  already tracked (in the index)?
      |
      |-- no  --> .gitignore works, file stays untracked
      |
      '-- yes --> .gitignore is ignored, changes still show
                      |
                      v
                  git rm --cached .env  --> now untracked
```
*Ignore rules only apply to untracked files.*

## How It Works
- `.gitignore` only stops Git from picking up untracked files.
- Once a file is in the index (e.g. committed earlier), Git keeps tracking it whatever `.gitignore` says.
- So the fix is to untrack the file, not to edit `.gitignore` again.

## Example
```bash
git rm --cached .env          # untrack, keep the file on disk
git rm -r --cached some-dir/  # -r for directories
git commit -m "Stop tracking .env"
git check-ignore -v .env      # debug which rule matches
```
- `--cached` removes it from the index only. Without it, Git deletes the file from disk too.
- Nuclear option: `git rm -r --cached .` then `git add .` to re-apply all ignore rules.

## Watch Out
- Teammates who pull this commit will have the file deleted from their working tree, so tell them to keep a copy.
- The file is still in past commits. If it held secrets, rotate them and see #18. This does not scrub history.
- Prevention: create `.gitignore` before the first commit (use a template), and commit `.env.example` instead.

## Remember
`.gitignore` doesn't untrack. Use `git rm --cached`.

## Script Overview
- **Hook:** "You added .env to .gitignore, so why is Git still tracking it?"
  - Show: Terminal where git status still lists .env as modified.
- **Point 1:** "Gitignore only affects untracked files. Tracked files stay tracked."
  - Show: Diagram: the already-tracked decision flow.
- **Point 2:** "Remove it from the index, not the disk, with rm dash dash cached."
  - Show: Terminal: git rm --cached .env, then git status.
- **Example:** "Rm cached, commit, and check-ignore tells you which rule matched."
  - Show: Code block from Example run in the terminal.
- **Takeaway:** "Gitignore doesn't untrack. Use git rm cached."
  - Show: Text overlay: also rotate any secret already committed.
