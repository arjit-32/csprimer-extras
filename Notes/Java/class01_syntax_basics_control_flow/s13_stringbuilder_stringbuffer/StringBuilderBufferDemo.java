package class01_syntax_basics_control_flow.s13_stringbuilder_stringbuffer;

/**
 * StringBuilderBufferDemo — Demonstrates mutable string operations,
 * capacity growth, and benchmark comparison between String (+), StringBuilder, and StringBuffer.
 */
public class StringBuilderBufferDemo {

    public static void main(String[] args) {
        System.out.println("=== 1. StringBuilder Core Operations ===");
        StringBuilder sb = new StringBuilder("Java");
        System.out.println("Initial string  : " + sb);
        System.out.println("Initial capacity: " + sb.capacity()); // 16 + 4 = 20

        sb.append(" 21");
        sb.append(" LTS");
        System.out.println("After appends   : " + sb);

        sb.insert(4, " Standard Edition");
        System.out.println("After insert    : " + sb);

        sb.delete(4, 21); // Removes " Standard Edition"
        System.out.println("After delete    : " + sb);

        sb.reverse();
        System.out.println("After reverse   : " + sb);
        sb.reverse(); // Flip back

        System.out.println("\n=== 2. Capacity Growth Formula ===");
        StringBuilder capDemo = new StringBuilder(); // Default 16
        System.out.println("Default capacity: " + capDemo.capacity());

        capDemo.append("1234567890123456"); // Exactly 16 chars
        System.out.println("Capacity at 16 chars: " + capDemo.capacity());

        capDemo.append("X"); // Exceeds 16 -> expands: (16 * 2) + 2 = 34
        System.out.println("Capacity after 17th char (new = old*2 + 2): " + capDemo.capacity());

        System.out.println("\n=== 3. Performance Benchmark (15,000 Appends) ===");
        int iterations = 15_000;

        // 1. String concatenation with '+'
        long startStr = System.currentTimeMillis();
        String s = "";
        for (int i = 0; i < iterations; i++) {
            s += "a";
        }
        long durationStr = System.currentTimeMillis() - startStr;

        // 2. StringBuilder (Non-synchronized)
        long startSb = System.currentTimeMillis();
        StringBuilder fastSb = new StringBuilder();
        for (int i = 0; i < iterations; i++) {
            fastSb.append("a");
        }
        long durationSb = System.currentTimeMillis() - startSb;

        // 3. StringBuffer (Synchronized)
        long startSbf = System.currentTimeMillis();
        StringBuffer threadSafeBuf = new StringBuffer();
        for (int i = 0; i < iterations; i++) {
            threadSafeBuf.append("a");
        }
        long durationSbf = System.currentTimeMillis() - startSbf;

        System.out.printf("String (+) concatenation : %,d ms (Slow O(N^2) heap allocations)%n", durationStr);
        System.out.printf("StringBuffer (Thread-safe): %,d ms%n", durationSbf);
        System.out.printf("StringBuilder (Fastest)  : %,d ms%n", durationSb);
        System.out.println("Conclusion: StringBuilder is orders of magnitude faster for single-threaded string construction.");
    }
}
