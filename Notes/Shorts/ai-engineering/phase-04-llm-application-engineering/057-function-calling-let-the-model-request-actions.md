# Function Calling: Let the Model Request Actions

- **Series:** AI Engineering → Phase 4: LLM Application Engineering (#57)
- **Why it matters:** It is how an LLM goes from only talking to triggering real actions and fetching live data.

## Overview
A model cannot reach live data or your systems. With function calling you give it a menu of functions. It does not run them: it replies "call get_leave_balance with employee_id=42", your code runs it, and you hand the result back.

## Diagram
```text
your code --messages + tool list--> model
          <-- tool call (name + args) --
   validate, then run the function
          --tool result--> model
          <-- final answer --
```
*The model only requests. Your code runs the function.*

## How It Works
- Declare tools: name, description, parameter schema.
- The model either answers or returns a tool name plus JSON arguments.
- Your code validates and runs it, then sends back a tool-result message.
- The model writes the final answer. Message formats differ by provider.

## Example
```python
tool = {"name": "get_leave_balance",
        "description": "Get remaining leave days for an employee",
        "parameters": {"type": "object",
          "properties": {"employee_id": {"type": "integer"}},
          "required": ["employee_id"]}}
# model reply: {"tool": "get_leave_balance", "args": {"employee_id": 42}}
```
- The description is what the model reads to pick the tool. The reply is a request, nothing has run.

## Watch Out
- Few, well-scoped tools beat many overlapping ones.
- Never pass model arguments straight into queries or commands.

## Key Takeaways
- The model requests, your code executes.
- Clear descriptions and tight schemas improve tool choice.
- Each round trip adds latency and tokens.

## Remember
The model asks for an action; your code decides whether to run it.

## Visuals to Pull Up
Source pages with a relevant diagram, to screenshot mid-short and credit on screen. Images not yet verified: open each link and check the usage terms.
- [IBM: what is tool calling (flow of request, execute, result)](https://www.ibm.com/think/topics/tool-calling) · credit: IBM
- [chatlas docs: how tool calling works](https://posit-dev.github.io/chatlas/tool-calling/how-it-works.html) · credit: Posit / chatlas
