# MCP Tools, Resources and Prompts Explained

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#124)
- **Why it matters:** Choosing the right primitive decides who controls what: the model, the app, or the user.

## Overview
MCP servers offer three primitives. Not everything is an action: some things are data to read and others are reusable templates. Each primitive has a different controller.

## How It Works
- Tools (verbs, model-controlled): functions with a name, description and input schema. They can have side effects, so risky ones usually need confirmation.
- Resources (nouns, application-controlled): read-only context identified by URIs, with optional URI templates.
- Prompts (templates, user-controlled): named templates with arguments that return ready-made messages, often shown as slash commands.
- Servers declare which primitives they support at connection time.

## Example
A knowledge assistant server:
- Tool: `search_policies(query)`, triggered by the model.
- Resource: `policy://leave/2025`, attached by the app or user.
- Prompt: `answer_with_citations(question)`, picked by the user.

## Watch Out
- Many clients support only tools well, so check resource and prompt support first.
- A URI is not permission; resources still need access control.

## Key Takeaways
- Tool is a verb the model calls.
- Resource is a noun the app reads.
- Prompt is a template the user picks.

## Remember
Tool is a verb the model calls, resource is a noun the app reads, prompt is a template the user picks.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [MCP docs: Server concepts (tools, resources, prompts)](https://modelcontextprotocol.io/docs/learn/server-concepts) · credit: Model Context Protocol project
