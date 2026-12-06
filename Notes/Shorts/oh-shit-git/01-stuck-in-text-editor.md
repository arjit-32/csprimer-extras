# I'm Stuck in a Text Editor!

- **Series:** Oh Sh*t Git → Mistake Recovery (#1)
- **Why it matters:** Every dev hits this the first time `git commit` opens Vim, and it is the most common "Git is broken" moment.

## Overview
You ran `git commit` without `-m`, and a strange editor opened that won't let you type or quit. Git is waiting for a commit message, and you don't know the editor's keys.

## How It Works
- Without `-m`, Git writes a template to `.git/COMMIT_EDITMSG` and launches your configured editor.
- Git picks the editor from `GIT_EDITOR`, then `core.editor`, then `VISUAL`/`EDITOR`, then a default, often Vim.
- Vim starts in Normal mode: keys are commands, not text. Press `i` to type.
- When the editor closes, Git reads the file. An empty message (only `#` comment lines) aborts the commit.

## Example
```bash
# Esc, then :q!   -> quit without saving (:qa! also works), commit aborted
# Esc, then :wq   -> save the message, commit is made
git config --global core.editor "code --wait"   # stop it happening again
```
- `:q!` gives an empty message, so Git aborts. Staged changes are untouched, nothing is lost.
- `--wait` is required, otherwise Git thinks the editor finished instantly and aborts.
- Nano users: `git config --global core.editor nano`.

## Watch Out
- Set `core.editor` once, or always use `git commit -m "message"`.
- Without `--wait`, GUI editors make Git abort with an empty message.

## Remember
Esc, then `:q!` to leave, `:wq` to commit, and set a real editor.

## Script Overview
- **Hook:** "You typed git commit and now you can't type, save, or quit. What happened?"
  - Show: Face-to-camera, then a terminal frozen in Vim with the cursor blinking.
- **Point 1:** "No dash m flag, so Git opened its default editor, usually Vim."
  - Show: Terminal running git commit with no -m, Vim opening.
- **Point 2:** "Vim starts in Normal mode, where keys are commands, not text."
  - Show: Text overlay: Normal mode vs Insert mode, pressing i.
- **Point 3:** "Escape, colon q bang quits and aborts. Your staged files are safe."
  - Show: Terminal: Esc then :q! and git status showing staged files intact.
- **Example:** "To commit instead, press i, type, Escape, colon w q."
  - Show: Code block from Example: :q!, :wq and the core.editor config line.
- **Takeaway:** "Escape, colon q bang to leave, colon w q to commit, and set a real editor."
  - Show: Text overlay with the three key sequences.
