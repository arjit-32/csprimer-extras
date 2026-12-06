# IAM for AI Engineers: Least Privilege in Practice

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#174)
- **Why it matters:** A leaked or over-permissioned AI service can read your data, run up bills or call models it should not.

## Overview
Cloud services need permission to call other services (read a bucket, call a model, fetch a secret), and broad admin access is easy but dangerous. Without least privilege, one bug, a prompt injection reaching a tool, or a leaked credential can touch everything in the account. IAM answers who can do what on which resource, under what conditions.

## How It Works
- Attach an IAM **role** to the running service instead of storing long-lived access keys in code or env.
- A **policy** lists allowed actions on specific resources (e.g. read one bucket prefix, invoke one model).
- Everything not allowed is denied by default; an explicit deny wins.
- Use separate roles per service (API, ingestion worker, admin job) so blast radius stays small.
- Start narrow, add what logs show you need, and tighten over time with access analysis tools.

## Example
```json
{
  "Effect": "Allow",
  "Action": "s3:GetObject",
  "Resource": "arn:aws:s3:::kb-docs/public/*"
}
```
Simplified policy shape: read only, that bucket only, that prefix only. Compare `"Action": "*", "Resource": "*"`, which is full access to everything.

## Watch Out
- Starting with admin access in development and never tightening it.
- If an agent has tools, the tool's permissions are the real limit of what a prompt injection can do; keep them narrow.
- Prefer roles with temporary credentials over static keys, and let the model-calling role invoke only the models you use.
- Keep an audit trail so you can see who called what.

## Remember
Start narrow, add only what logs prove you need, and never ship with admin.

## Script Overview
- **Hook:** "Your AI service has admin access. It is one bad prompt from disaster."
  - Show: Face-to-camera with a text overlay of a policy containing a star for action and resource.
- **Point 1:** "IAM says who can do what on which resource; least privilege grants only the need."
  - Show: Overlay: who, what, which resource.
- **Point 2:** "Use roles with temporary credentials, one role per service."
  - Show: Overlay of three separate service roles.
- **Point 3:** "Tool permissions cap what a prompt injection can do."
  - Show: Text overlay: injected prompt reaching a tool with narrow rights.
- **Example:** "A policy that allows only GetObject on one bucket prefix."
  - Show: The JSON policy in an editor with the Action and Resource lines highlighted.
- **Takeaway:** "Start narrow, add only what logs prove you need, never ship with admin."
  - Show: Face-to-camera with the Remember line as a text overlay.
