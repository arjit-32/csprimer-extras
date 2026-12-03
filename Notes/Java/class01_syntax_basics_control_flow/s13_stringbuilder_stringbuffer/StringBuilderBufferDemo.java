package class01_syntax_basics_control_flow.s13_stringbuilder_stringbuffer;

/**
 * StringBuilderBufferDemo — mutable buffers, capacity growth, and the O(n²) loop-concatenation cost.
 */
public class StringBuilderBufferDemo {

    public static void main(String[] args) {

        System.out.println("=== 1. Core operations (all return 'this', so they chain) ===");
        StringBuilder sb = new StringBuilder("Java");
        System.out.println("capacity of new StringBuilder(\"Java\"): " + sb.capacity());   // 20 = 16 + 4
        sb.append(" 21").append(" LTS");
        System.out.println(sb);                                 // Java 21 LTS
        sb.insert(4, " Standard Edition");
        System.out.println(sb);                                 // Java Standard Edition 21 LTS
        sb.delete(4, 21);                                       // end index exclusive
        System.out.println(sb);                                 // Java 21 LTS
        System.out.println(new StringBuilder("level").reverse());   // level (palindrome check idea)

        System.out.println("\n=== 2. Capacity growth: new = old * 2 + 2 ===");
        StringBuilder cap = new StringBuilder();
        System.out.println("default: " + cap.capacity());        // 16
        cap.append("1234567890123456");                          // exactly 16 chars
        System.out.println("16 chars: " + cap.capacity());       // 16
        cap.append("X");                                         // 17th char forces growth
        System.out.println("17 chars: " + cap.capacity());       // 34
        cap.append("Y".repeat(18));                              // 35 chars: 34 * 2 + 2 = 70
        System.out.println("35 chars: " + cap.capacity());       // 70

        System.out.println("\n=== 3. Equality gotcha ===");
        StringBuilder x = new StringBuilder("hi");
        StringBuilder y = new StringBuilder("hi");
        System.out.println("equals: " + x.equals(y) + ", contentEquals: " + "hi".contentEquals(y)); // false, true

        System.out.println("\n=== 4. Loop concatenation cost (timings vary by machine) ===");
        int n = 50_000;

        long t0 = System.nanoTime();
        String s = "";
        for (int i = 0; i < n; i++) s += "a";                    // copies the whole string each time
        long plusMs = (System.nanoTime() - t0) / 1_000_000;

        t0 = System.nanoTime();
        StringBuilder fast = new StringBuilder();
        for (int i = 0; i < n; i++) fast.append("a");
        long sbMs = (System.nanoTime() - t0) / 1_000_000;

        t0 = System.nanoTime();
        StringBuffer sync = new StringBuffer();
        for (int i = 0; i < n; i++) sync.append("a");
        long sbufMs = (System.nanoTime() - t0) / 1_000_000;

        System.out.println("String +      : " + plusMs + " ms   (O(n^2))");
        System.out.println("StringBuilder : " + sbMs + " ms   (amortised O(n))");
        System.out.println("StringBuffer  : " + sbufMs + " ms   (same algorithm + lock cost)");
        System.out.println("lengths equal : " + (s.length() == fast.length() && fast.length() == sync.length())); // true
    }
}
