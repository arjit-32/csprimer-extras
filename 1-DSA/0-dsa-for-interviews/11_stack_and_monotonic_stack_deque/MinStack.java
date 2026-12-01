import java.util.*;

/**
 * Min Stack                                             [Medium]
 * Category : Stack & Monotonic Stack / Deque
 * Pattern  : Stack that tracks the running minimum alongside each element
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design a stack that supports push, pop, top and retrieving the minimum
 * element, each in O(1) time.
 *
 *   push(val)  push val onto the stack.
 *   pop()      remove the top element.
 *   top()      return the top element.
 *   getMin()   return the smallest element currently in the stack.
 *
 * pop, top and getMin are only called on a non-empty stack.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example
 *   push(-2), push(0), push(-3)
 *   getMin() -> -3
 *   pop()
 *   top()    -> 0
 *   getMin() -> -2
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * -2^31 <= val <= 2^31 - 1
 * At most 3 * 10^4 calls in total.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Recomputing the minimum on demand is O(n) per call.
 * 2. When you push, you can already know what the minimum will be for everything at or below that element.
 * 3. Store (value, minSoFar) pairs, or a second stack of minimums, so pop restores the previous minimum automatically.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * All operations: O(1)    Space: O(n)
 *
 * Run: java MinStack.java
 */
public class MinStack {

    // ================= YOUR SOLUTION =================
    // The class itself is the design: implement the stubs below.
    public MinStack() {
        // TODO: initialise your data structures
    }

    public void push(int val) {
        // TODO: write your solution here
    }

    public void pop() {
        // TODO: write your solution here
    }

    public int top() {
        // TODO: write your solution here
        return 0;
    }

    public int getMin() {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        MinStack s = new MinStack();
        s.push(-2);
        s.push(0);
        s.push(-3);
        check("getMin after 3 pushes", s.getMin(), -3);
        s.pop();
        check("top after pop", s.top(), 0);
        check("getMin after pop", s.getMin(), -2);

        MinStack d = new MinStack();
        d.push(5);
        d.push(1);
        d.push(1);
        check("duplicate min", d.getMin(), 1);
        d.pop();
        check("duplicate min still there", d.getMin(), 1);
        d.pop();
        check("min restored", d.getMin(), 5);
        check("top restored", d.top(), 5);
        summary();
    }

    // ---- tiny test helper (no libraries needed) ----
    static int passed = 0, failed = 0;

    static void check(String name, Object actual, Object expected) {
        boolean ok = Objects.deepEquals(actual, expected);
        if (ok) passed++; else failed++;
        System.out.println((ok ? "PASS  " : "FAIL  ") + name
                + (ok ? "" : "  expected=" + show(expected) + "  actual=" + show(actual)));
    }

    static String show(Object o) {
        return o instanceof Object[] ? Arrays.deepToString((Object[]) o)
                : o instanceof int[] ? Arrays.toString((int[]) o)
                : o instanceof long[] ? Arrays.toString((long[]) o)
                : o instanceof char[] ? Arrays.toString((char[]) o)
                : o instanceof boolean[] ? Arrays.toString((boolean[]) o)
                : String.valueOf(o);
    }

    static void summary() {
        System.out.println("\n" + passed + " passed, " + failed + " failed");
    }
}
