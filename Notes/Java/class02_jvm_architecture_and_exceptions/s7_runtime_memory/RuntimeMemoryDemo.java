package class02_jvm_architecture_and_exceptions.s7_runtime_memory;

import java.util.ArrayList;
import java.util.List;

/**
 * RuntimeMemoryDemo — stack frames vs heap objects, plus both classic memory errors.
 *
 * Run normally for parts 1-2. For part 3 use a tiny heap so it fails fast:
 *   java -Xmx32m class02_jvm_architecture_and_exceptions.s7_runtime_memory.RuntimeMemoryDemo oom
 */
public class RuntimeMemoryDemo {

    record Order(String id, int qty) { }

    // static field: lives in the Class mirror on the heap
    static final String STORE = "Main Warehouse";

    static double priceOf(Order o) {
        double unit = 19.99;                 // local primitive -> lives in this frame
        return o.qty() * unit;               // o is a copy of the REFERENCE; same heap object
    }

    static int recurse(int depth) {
        return recurse(depth + 1);           // no base case -> one frame per call
    }

    static int deepest = 0;
    static void measure(int depth) {
        deepest = depth;
        measure(depth + 1);
    }

    public static void main(String[] args) {
        // ---- 1. Frames and references -----------------------------------------------
        int qty = 3;                                   // primitive in main's frame
        Order order = new Order("A-101", qty);         // object on heap; 'order' = reference
        Order alias = order;                           // second reference, SAME object
        System.out.println("same object? " + (order == alias));            // true
        System.out.printf("total = %.2f%n", priceOf(order));               // total = 59.97

        // ---- 2. StackOverflowError ---------------------------------------------------
        try {
            measure(1);
        } catch (StackOverflowError e) {
            // The depth varies with -Xss and JIT state; typically 10,000 - 50,000
            System.out.println("StackOverflowError after ~" + deepest + " frames");
        }

        // ---- 3. OutOfMemoryError (only when asked) -----------------------------------
        if (args.length > 0 && args[0].equals("oom")) {
            List<byte[]> leak = new ArrayList<>();      // reachable from a local -> never collected
            try {
                while (true) {
                    leak.add(new byte[1024 * 1024]);    // 1 MB each
                }
            } catch (OutOfMemoryError e) {
                int held = leak.size();
                leak = null;                            // make it collectable so we can still print
                System.out.println("OutOfMemoryError after ~" + held + " MB: " + e.getMessage());
                // -> "Java heap space"
            }
        } else {
            System.out.println("(pass 'oom' and -Xmx32m to see OutOfMemoryError: Java heap space)");
        }
    }
}
