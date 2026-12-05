# Queues, Deques & PriorityQueue

## 1. The `Queue<E>` Interface (FIFO)
A `Queue` models a First-In, First-Out sequence (like a line of people at a counter).

### Summary of Queue Methods:
Each queue operation comes in two forms: one that throws an exception if the operation fails, and one that returns a special value (`false` or `null`):

| Operation Type | Throws Exception | Returns Special Value (`false`/`null`) |
| :--- | :--- | :--- |
| **Insert** | `add(e)` | `offer(e)` (Best practice) |
| **Remove** | `remove()` | `poll()` (Best practice) |
| **Examine** | `element()` | `peek()` (Best practice) |

---

## 2. The `Deque<E>` Interface (Double-Ended Queue)
A `Deque` ("deck") supports element insertion and removal at **both endpoints**:
- Can be used as a **FIFO Queue**: `offerLast(e)` and `pollFirst()`.
- Can be used as a **LIFO Stack**: `push(e)` and `pop()`.

> **Modern Practice Tip**:
> In modern Java, **never use `java.util.Stack`**! `Stack` is a legacy Java 1.0 class that extends `Vector` and synchronizes every single method, causing severe lock overhead.
> **Always use `Deque<E> stack = new ArrayDeque<>();`** for stack operations!

---

## 3. Core Queue Implementations

| Implementation | Underlying Data Structure | Ordering | Time Complexity | Notes |
| :--- | :--- | :--- | :--- | :--- |
| **`ArrayDeque<E>`** | Resizable circular array | FIFO or LIFO | $O(1)$ amortized | Blazing fast; cache-friendly; no nulls. |
| **`LinkedList<E>`** | Doubly-linked list nodes | FIFO or LIFO | $O(1)$ | Higher memory overhead per node. |
| **`PriorityQueue<E>`**| **Binary Min-Heap array** | **Priority-based** | $O(\log n)$ insert/remove; $O(1)$ peek | Smallest/highest-priority element served first! |
