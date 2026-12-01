import java.util.*;

/**
 * Reverse Bits                                          [Easy]
 * Category : Greedy & Bit Manipulation
 * Pattern  : Bit shifting: build the result by shifting in one bit at a time
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Reverse the order of the 32 bits of an integer and return the result.
 * Bit 0 becomes bit 31, bit 1 becomes bit 30, and so on. The value is
 * treated as an unsigned 32-bit pattern (the returned Java int may be
 * negative).
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : n = 00000010100101000001111010011100 (43261596)
 *   Output: 00111001011110000010100101000000 (964176192)
 *
 * Example 2
 *   Input : n = 11111111111111111111111111111101 (4294967293)
 *   Output: 10111111111111111111111111111111 (3221225471)
 *
 * Example 3
 *   Input : n = 0
 *   Output: 0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * The input is a 32-bit pattern.
 * Tests use bits("...") to build ints from binary strings.
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Loop 32 times: take the lowest bit of n and append it to the result.
 * 2. result = (result << 1) | (n & 1); n >>>= 1.
 * 3. Use >>> (unsigned shift) so the sign bit is not smeared. For many calls, swap halves / bytes with masks.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(32) = O(1)    Space: O(1)
 *
 * Run: java ReverseBits.java
 */
public class ReverseBits {

    // ================= YOUR SOLUTION =================
    static int reverseBits(int n) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", reverseBits(bits("00000010100101000001111010011100")), bits("00111001011110000010100101000000"));
        check("Example 2", reverseBits(bits("11111111111111111111111111111101")), bits("10111111111111111111111111111111"));
        check("Zero", reverseBits(bits("00000000000000000000000000000000")), bits("00000000000000000000000000000000"));
        check("All ones", reverseBits(bits("11111111111111111111111111111111")), bits("11111111111111111111111111111111"));
        check("Only lowest bit", reverseBits(bits("00000000000000000000000000000001")), bits("10000000000000000000000000000000"));
        check("Alternating", reverseBits(bits("01010101010101010101010101010101")), bits("10101010101010101010101010101010"));
        summary();
    }

    // Build an int from a binary string (handles all 32 bits, including the sign bit).
    static int bits(String s) {
        return Integer.parseUnsignedInt(s, 2);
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
