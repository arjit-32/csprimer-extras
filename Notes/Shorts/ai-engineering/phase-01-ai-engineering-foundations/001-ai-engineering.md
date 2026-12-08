# What Does an AI Engineer Actually Build?

- **Series:** AI Engineering → Phase 1 — AI Engineering Foundations (#1)
- **Why it matters:** It tells you what the job really is: shipping reliable software around models, not training models.

## Overview
An AI engineer builds products on top of existing models: search over company docs, support assistants, summarizers. The model is one component; the job is everything around it that makes it dependable.

## How It Works
- Start from a business problem, such as employees who can't find answers in internal docs.
- Pick an existing model, usually via API, instead of training one.
- Build the system around it: input validation, retrieval of private data, prompts, output checks.
- Add the production layer (logging, evaluation, cost limits, security) and iterate on measured quality.

## Example
An enterprise knowledge assistant:

- **Train a new base model**: ML researchers / labs
- **Call, prompt and validate the model; retrieve company docs**: AI engineer
- **Auth, API, deployment, monitoring**: AI engineer + backend team

Most of this is ordinary engineering with one non-deterministic component in the middle.

## Watch Out
- Weeks spent on prompts and none on evaluation and error handling is the classic mistake.
- Don't assume you must train or fine-tune; an API plus good retrieval is often enough.

## Key Takeaways
- AI engineering means building reliable systems around existing models.
- Most of the work is data, validation, evaluation and operations, not model training.
- Backend skills (APIs, queues, auth, observability) transfer directly.

## Remember
AI engineering is software engineering where one dependency sometimes makes things up.
