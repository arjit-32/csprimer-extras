# Git is Ignoring My .gitignore!

- **Series:** Oh Sh*t Git → Mistake Recovery (#9)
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
- The file is still in past commits. If it held secrets, rotate them and see short 11. This does not scrub history.
- Prevention: create `.gitignore` before the first commit (use a template), and commit `.env.example` instead.

## Key Takeaways
- `.gitignore` only affects untracked files. It never untracks anything.
- Fix: `git rm --cached <file>`, then commit. The file stays on disk.
- The file is still in history. If it held secrets, rotate them (short 11).

## Remember
`.gitignore` doesn't untrack. Use `git rm --cached`.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Kinsta: why .gitignore isn't working](https://kinsta.com/blog/gitignore-not-working/) · credit: Kinsta
- [Graphite: troubleshooting git ignore](https://graphite.com/guides/troubleshooting-git-ignore-is-not-working) · credit: Graphite
