# I Pulled and Everything Broke!

- **Series:** Oh Sh*t Git → Mistake Recovery (#9)
- **Why it matters:** Merge conflicts are inevitable in teams, and the markers look scary until you know how to read them.

## Overview
You ran `git pull` and files now contain `<<<<<<< HEAD`, `=======`, `>>>>>>>`, and Git says "CONFLICT". Both sides changed the same lines and Git needs you to choose.

## How It Works
- `git pull` = `git fetch` + `git merge` (or rebase, if configured).
- Git merges automatically unless both sides changed the same lines. Then it writes both versions into the file and pauses.
- Between `<<<<<<< HEAD` and `=======` is your version. Between `=======` and `>>>>>>>` is theirs (incoming).

## Example
```bash
git status                 # lists files "both modified"
# edit each file: keep the right code, delete the <<<, ===, >>> lines
git add <file>             # mark as resolved
git commit                 # finish the merge (or: git merge --continue)
```
- The result can be your side, theirs, or a mix. Then run tests.
- One side whole: `git checkout --ours <file>` or `--theirs <file>`.
- Want out? `git merge --abort` (see #10).

## Watch Out
- During a rebase, ours and theirs are swapped.
- Editors like VS Code offer Accept Current / Incoming / Both buttons.
- Prevention: pull often, keep branches short, commit small, and commit or stash before pulling.

## Remember
Read the markers, pick the right code, delete the symbols, `git add`, commit.

## Script Overview
- **Hook:** "Git pull just wrote angle brackets all through your code. Panic, or fine?"
  - Show: Editor with conflict markers and the CONFLICT message in the terminal.
- **Point 1:** "Pull is fetch plus merge. Conflicts happen when both sides changed the same lines."
  - Show: Text overlay: git pull = fetch + merge.
- **Point 2:** "Above the equals line is yours. Below it is theirs, the incoming change."
  - Show: Editor with the HEAD and incoming sections highlighted.
- **Point 3:** "Pick the right code, delete the markers, then add and commit."
  - Show: Screen recording of resolving the file.
- **Example:** "Status, edit the file, git add, git commit, and the merge is done."
  - Show: Code block from Example run end to end.
- **Takeaway:** "Read the markers, pick the right code, delete the symbols, add, commit."
  - Show: Text overlay of the four steps.
