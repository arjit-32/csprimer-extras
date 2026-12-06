# Design an AI Feature Inside an Existing Product

- **Series:** AI Engineering → Phase 10 — Real-World AI Architecture (#191)
- **Why it matters:** Most AI engineering is adding AI to a product that already exists, not building a new app.

## Overview
Real products already have users, data, permissions, APIs and workflows, and a bolted-on chatbot that ignores them is unreliable and risky. The design question is which user problem AI solves better than the current approach, and how it fits safely. Start from the user's task, not the model.

## How It Works
- Pick a narrow, valuable task with a measurable outcome (for example summarize a support ticket thread or draft a reply).
- Decide the interaction: a suggestion the user accepts, an assistive action, or an autonomous one. Start with human-in-the-loop.
- Reuse existing auth, data APIs and permissions; send the model only the data it needs.
- Define quality metrics and a small evaluation set before building.
- Plan a fallback to the old flow, a feature flag, gradual rollout and a feedback button.

## Example
Add "Summarize this ticket" to a support tool:

- **Task**: Summarize ticket thread in 3 bullets
- **Data**: Only that ticket, via existing API with user's permissions
- **UX**: Summary shown with edit and thumbs up/down
- **Failure**: Button hides or shows the raw thread
- **Rollout**: Feature flag, 5% of agents first

## Watch Out
- Keep AI behind a clear service boundary so models and prompts can change without touching the product.
- Latency matters for UX: stream, show progress, or precompute asynchronously.
- Never make the AI path the only way to complete a critical task.
- Do not build the AI first and find the use case later; measure adoption and task success, not only model scores.

## Remember
Start from the user's task and wrap AI in your existing auth, data and UI, with a fallback.

## Script Overview
- **Hook:** "Most AI work is adding AI to a product that already exists."
  - Show: face-to-camera with a text overlay: existing product plus AI
- **Point 1:** "Pick one narrow, measurable user task, not a general chatbot."
  - Show: text overlay: one task, one metric
- **Point 2:** "Reuse existing auth and permissions, and start with a human in the loop."
  - Show: text overlay: existing auth, human approves
- **Point 3:** "Plan a fallback, a feature flag and gradual rollout."
  - Show: text overlay: fallback, flag, 5 percent rollout
- **Example:** "A Summarize this ticket button, flagged to five percent of agents first."
  - Show: the Example list on screen, or a simple mock-up of the button
- **Takeaway:** "Start from the task and wrap AI in what you already have."
  - Show: face-to-camera with the Remember line as text overlay
