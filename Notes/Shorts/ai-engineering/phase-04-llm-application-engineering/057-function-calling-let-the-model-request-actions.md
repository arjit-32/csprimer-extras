# Function Calling: Let the Model Request Actions

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#57)
- **Why it matters:** It is how an LLM goes from only talking to triggering real actions and fetching live data.

## Overview
A model has no access to live data or your systems. Function calling gives it a menu of functions: it does not run them but replies in structured form, e.g. "call get_leave_balance with employee_id=42", your code runs it, and you hand the result back. This replaces guessing intent from free text.

## Diagram
```text
your code                         model
   |-- messages + tool list ------->|
   |                                |  decides to use a tool
   |<-- tool call (name + args) ----|
   |                                |
   | validate, then run function    |
   |                                |
   |-- tool result ---------------->|
   |<-- final answer ---------------|
```
*The model only requests; your code runs the function.*

## How It Works
- You declare tools (name, description, parameter schema) and send them with the messages.
- The model either answers directly or returns a tool call: tool name plus arguments as JSON.
- Your code validates and runs the function.
- You send the result back as a tool-result message, and the model writes the final answer.
- Names and message formats differ by provider, but the loop is the same.

## Example
```python
tools = [{
    "name": "get_leave_balance",
    "description": "Get remaining leave days for an employee",
    "parameters": {"type": "object",
        "properties": {"employee_id": {"type": "integer"}},
        "required": ["employee_id"]},
}]
# model reply (shape varies by provider):
# {"tool": "get_leave_balance", "args": {"employee_id": 42}}
```
The description is what the model reads to choose the tool, so write it clearly. The reply is a request, not a result; nothing has run yet.

## Watch Out
- Clear names, descriptions and tight parameter schemas improve tool choice.
- Fewer, well-scoped tools beat dozens of overlapping ones.
- Each round trip adds latency and tokens.
- Common mistake: letting the model's arguments flow straight into queries or commands (#58).

## Remember
The model asks for an action; your code decides whether and how to run it.

## Script Overview
- **Hook:** "How does an LLM check your leave balance when it cannot touch your systems?"
  - Show: face-to-camera, then the Diagram.
- **Point 1:** "You declare tools with names, descriptions and parameter schemas."
  - Show: the code block's tools definition.
- **Point 2:** "The model replies with a structured request and executes nothing."
  - Show: the Diagram's tool call arrow.
- **Point 3:** "Your code runs it and returns the result for the final answer."
  - Show: the Diagram's result and answer arrows.
- **Example:** "A get_leave_balance definition and the call the model might return."
  - Show: the code block, highlighting the commented reply.
- **Takeaway:** "The model requests, your code acts."
  - Show: face-to-camera with the Remember line overlaid.
