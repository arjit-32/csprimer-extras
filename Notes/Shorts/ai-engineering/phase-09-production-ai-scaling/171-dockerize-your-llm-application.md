# Dockerize Your LLM Application

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#171)
- **Why it matters:** A container makes your AI service run the same on your laptop, CI and production.

## Overview
"Works on my machine" breaks when the Python version, system libraries or package versions differ. A Docker image packages your app and its dependencies into one reproducible unit. Secrets stay outside it.

## How It Works
- An image is the frozen recipe; a container is one running copy of it.
- Start from a slim base image pinned to a version.
- Copy `requirements.txt` and install first, then copy code. Layers are cached, so code-only changes skip the slow install.
- Pass API keys as environment variables at run time. Never bake them in.

## Example
```dockerfile
FROM python:3.12-slim
WORKDIR /app
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt
COPY . .
CMD ["uvicorn", "main:app", "--host", "0.0.0.0", "--port", "8000"]
```
- Run it with `docker run -p 8000:8000 -e GEMINI_API_KEY=... my-assistant`.
- Host `0.0.0.0` makes the port reachable from outside the container.

## Watch Out
- Add a `.dockerignore` for `.env`, `.git` and virtualenvs, or `COPY . .` ships your secrets to anyone who can pull the image.
- Self-hosted model weights are huge: download or mount them at startup, not in the image.

## Key Takeaways
- An image packages code and dependencies, not secrets.
- Order the Dockerfile so dependencies are cached and code changes are cheap.
- Inject keys at run time with `-e` or a secrets service.

## Remember
The image is the recipe, the container is the meal, and secrets arrive at serving time.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [Docker docs: how image layers and the build cache work](https://docs.docker.com/learn/content/how-image-layers-and-the-build-cache-work/) · credit: Docker Docs
