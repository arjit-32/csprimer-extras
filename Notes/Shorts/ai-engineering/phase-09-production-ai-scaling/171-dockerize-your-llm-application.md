# Dockerize Your LLM Application

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#171)
- **Why it matters:** A container makes your AI service run the same on your laptop, CI and production.

## Overview
Python apps depend on an interpreter version, system libraries and pinned packages, so "works on my machine" breaks when any differ. A Docker image packages the app and its dependencies into one reproducible unit. Without it, deployments drift and the assistant behaves differently or crashes on a new server.

## How It Works
- An image is a frozen recipe plus ingredients; a container is one running copy. Code and libraries go inside; secrets and config come from outside.
- Start from a slim base image pinned to a version.
- Copy `requirements.txt` first and install, then copy code; layers are cached, so installs are skipped when only code changes.
- Set a start command (e.g. uvicorn on 0.0.0.0) and pass API keys as environment variables at run time, never baked in.
- Add a `.dockerignore` so `.env`, `.git` and virtualenvs stay out.

## Example
```dockerfile
FROM python:3.12-slim
WORKDIR /app
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt
COPY . .
CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8000"]
```
Run: `docker run -p 8000:8000 -e GEMINI_API_KEY=... my-assistant`. Requirements are copied first for layer caching, host `0.0.0.0` makes the port reachable from outside, and the key is injected with `-e`.

## Watch Out
- Copying `.env` into the image leaks secrets to anyone who can pull it.
- Pin base image and dependency versions; keep images small so they pull and scale faster.
- Run as a non-root user and scan images for vulnerabilities.
- Model weights are large: for self-hosted models, mount or download them at startup instead of bloating the image.

## Remember
The image is the recipe, the container is the meal, and secrets are brought at serving time.

## Script Overview
- **Hook:** "'Works on my machine' is not a deployment strategy."
  - Show: Face-to-camera, then a text overlay of the phrase with a strike-through.
- **Point 1:** "An image packages code and dependencies; a container is one running copy."
  - Show: Overlay: recipe versus meal.
- **Point 2:** "Copy requirements first so Docker caches the dependency layer."
  - Show: The Dockerfile in an editor, the first COPY line highlighted.
- **Point 3:** "Inject API keys at run time and keep the env file out of the image."
  - Show: Terminal showing the docker run command with -e.
- **Example:** "A slim Python image running uvicorn on 0.0.0.0, with the key passed in."
  - Show: The Dockerfile code block, then the docker run line.
- **Takeaway:** "The image is the recipe, the container is the meal, and secrets arrive at serving time."
  - Show: Face-to-camera with the Remember line as a text overlay.
