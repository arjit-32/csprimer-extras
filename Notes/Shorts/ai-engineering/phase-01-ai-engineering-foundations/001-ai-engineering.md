# What Does an AI Engineer Actually Build?

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#1)
- **Why it matters:** It tells you what the job really is: shipping reliable software around models, not training models.

## Overview
An AI Engineer builds products on top of existing models: search over company docs, support assistants, summarizers. Without this role the model stays a notebook demo, because someone has to handle data in, validation, retries, cost and security.

## How It Works
- Start from a business problem, such as employees who can't find answers in internal docs.
- Pick an existing model, usually via API, instead of training one.
- Build the system around it: input validation, retrieval of private data, prompts, tool calls, output checks.
- Add the production layer: logging, evaluation, cost limits, security, deployment.
- Iterate on measured quality, not gut feeling.

## Example
Who usually owns what on an enterprise knowledge assistant:

- **Train a new base model**: ML researchers / labs
- **Call a model, prompt it, validate output**: AI Engineer
- **Retrieve company docs for the model**: AI Engineer
- **Auth, API, deployment, monitoring**: AI Engineer + backend team

Most of the table is ordinary engineering with one non-deterministic component in the middle.

## Watch Out
- Cost and latency come from your design (how much context you send, how many calls), not just the model.
- Common mistake: weeks on prompts, none on evaluation and error handling.
- Common mistake: assuming you must train or fine-tune when an API plus good retrieval is enough.
- Backend skills (APIs, queues, auth, observability) transfer directly.

## Remember
AI Engineering is software engineering where one dependency sometimes makes things up.

## Script Overview
- **Hook:** "Everyone thinks an AI Engineer trains models. Mostly, they do not."
  - Show: Face-to-camera, then text overlay: "Train a model?" crossed out.
- **Point 1:** "The model already exists; you build the system around it."
  - Show: Text overlay: Problem -> API model -> system around it.
- **Point 2:** "Treat it like a powerful but unreliable third-party service."
  - Show: Face-to-camera with the words "unreliable dependency" on screen.
- **Point 3:** "Retries, auth, logging and tests are skills you already have."
  - Show: Text overlay listing: timeouts, auth, logging, tests, deployment.
- **Example:** "A knowledge assistant is mostly ordinary backend work with one odd component."
  - Show: The ownership list from the Example section, highlighting the AI Engineer rows.
- **Takeaway:** "AI Engineering is software engineering where one dependency sometimes makes things up."
  - Show: Face-to-camera, Remember line as a text overlay.
