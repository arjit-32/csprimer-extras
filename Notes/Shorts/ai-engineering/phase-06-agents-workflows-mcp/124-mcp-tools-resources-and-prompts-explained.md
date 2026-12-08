# MCP Tools, Resources and Prompts Explained

- **Series:** AI Engineering → Phase 6: AI Agents, Workflows & MCP (#124)
- **Why it matters:** Choosing the right primitive decides who controls what: the model, the app, or the user.

## Overview
MCP servers offer three primitives: tools, resources and prompts. Not everything is an action; some things are data to read and others are reusable templates. Separating them lets clients treat each appropriately.

## How It Works
- **Tools** (verbs, model-controlled): functions with a name, description and input schema. They can have side effects, so hosts typically ask confirmation on risky ones.
- **Resources** (nouns, application-controlled): read-only context identified by URIs. Servers may offer URI templates for parameterized ones.
- **Prompts** (templates, user-controlled): named templates with optional arguments returning ready-made messages, often shown as commands or menu items.
- Servers declare which primitives they support during initialization.
- Rule of thumb: action or computed answer, use a tool; data to read, a resource; a packaged workflow prompt, a prompt.

## Example
A knowledge assistant server:

- **Tool**: Example: `search_policies(query)`; Who triggers: Model
- **Resource**: Example: `policy://leave/2025` (full policy text); Who triggers: App or user attaches it
- **Prompt**: Example: `answer_with_citations(question)`; Who triggers: User picks it

## Watch Out
- Many servers only implement tools; that is fine and best supported. Support for resources and prompts varies by client, so check first.
- A URI is not permission: resources still need access control.
- Keep tool outputs small; for big data, return a resource link or summary.
- Common mistake: turning every data source into a tool when a resource would do.

## Remember
Tool is a verb the model calls, resource is a noun the app reads, prompt is a template the user picks.

## Script Overview
- **Hook:** "Not everything an MCP server offers is a tool. What are the other two?"
  - Show: Face-to-camera, then a text overlay: tools, resources, prompts.
- **Point 1:** "Tools are verbs the model calls, and they can have side effects."
  - Show: Text overlay: 'search_policies(query)' labelled Model.
- **Point 2:** "Resources are read-only data by URI; prompts are templates the user picks."
  - Show: Text overlay: 'policy://leave/2025' and 'answer_with_citations'.
- **Point 3:** "Each primitive is controlled by a different party: model, app, user."
  - Show: The three Example bullets as a list with who triggers each.
- **Example:** "A search tool, a leave policy resource and a citation prompt in one server."
  - Show: The Example list on screen.
- **Takeaway:** "Verb, noun, template: pick the right primitive."
  - Show: Face-to-camera with the Remember line as a text overlay.
