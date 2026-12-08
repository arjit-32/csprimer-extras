# IAM for AI Engineers: Least Privilege in Practice

- **Series:** AI Engineering → Phase 9 — Production AI & Scaling (#174)
- **Why it matters:** A leaked or over-permissioned AI service can read your data, run up bills or call models it should not.

## Overview
Your service needs permission to read a bucket, call a model or fetch a secret. Admin access is easy but dangerous: one bug, leaked credential or prompt injection reaching a tool can touch the whole account. IAM answers who can do what on which resource.

## How It Works
- Attach an IAM **role** to the running service instead of storing long-lived keys in code or env.
- A **policy** lists allowed actions on specific resources.
- Everything not allowed is denied by default, and an explicit deny always wins.
- Use a separate role per service (API, ingestion worker, admin job) to keep the blast radius small.

## Example
```json
{
  "Effect": "Allow",
  "Action": "s3:GetObject",
  "Resource": "arn:aws:s3:::kb-docs/public/*"
}
```
- Read only, one bucket, one prefix. Compare `"Action": "*", "Resource": "*"`, which is everything.

## Watch Out
- If an agent has tools, the tool's permissions are the real limit of what a prompt injection can do.
- Starting with admin in development and never tightening it.

## Key Takeaways
- Give each service a role with only the actions and resources it needs.
- Prefer roles with temporary credentials over static keys.
- Narrow permissions cap the damage of bugs, leaks and injections.

## Remember
Start narrow, add only what logs prove you need, and never ship with admin.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [AWS IAM: policy evaluation flow chart for a role](https://docs.aws.amazon.com/IAM/latest/UserGuide/reference_policies_evaluation-logic_policy-eval-basics.html) · credit: AWS Documentation
