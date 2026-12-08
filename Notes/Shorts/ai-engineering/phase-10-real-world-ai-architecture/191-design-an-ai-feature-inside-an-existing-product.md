# Design an AI Feature Inside an Existing Product

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#191)
- **Why it matters:** Most AI engineering is adding AI to a product that already exists, not building a new app.

## Overview
Real products already have users, data, permissions and workflows. A bolted-on chatbot that ignores them is unreliable and risky. Start from the user's task, not the model.

## How It Works
- Pick a narrow task with a measurable outcome, such as summarizing a support ticket.
- Start human-in-the-loop: a suggestion the user accepts or edits.
- Reuse existing auth, data APIs and permissions. Send the model only the data it needs.
- Build a small evaluation set first, and plan a fallback, a feature flag and gradual rollout.

## Example
```text
Feature:  "Summarize this ticket" in a support tool
Data:     only that ticket, via the existing API, user's permissions
UX:       3 bullets with edit and thumbs up/down
Failure:  button hides, or shows the raw thread
Rollout:  feature flag, 5% of agents first
```

## Watch Out
- Never make the AI path the only way to finish a critical task.
- Latency is UX: stream, show progress, or precompute in the background.

## Key Takeaways
- A narrow task beats a general chatbot.
- Wrap AI in your existing auth, data and UI, behind a clear service boundary.
- Measure adoption and task success, not just model scores.

## Remember
Start from the user's task, and always keep a fallback to the old flow.
