import java.util.*;

/**
 * Plus One                                              [Easy]
 * Category : Matrix & Grid Simulation
 * Pattern  : Digit-by-digit carry propagation from the right
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * digits stores a non-negative integer, most significant digit
 * first, with no leading zeros. Add one to the number and return
 * the resulting digits.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : digits = [1, 2, 3]
 *   Output: [1, 2, 4]
 *   Why   : 123 + 1 = 124.
 *
 * Example 2
 *   Input : digits = [4, 3, 2, 1]
 *   Output: [4, 3, 2, 2]
 *
 * Example 3
 *   Input : digits = [9]
 *   Output: [1, 0]
 *   Why   : 9 + 1 = 10.
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= digits.length <= 100
 * 0 <= digits[i] <= 9
 * digits has no leading zeros (except the number 0 itself)
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Do not convert to an integer: the number may be far larger than a
 *    long.
 * 2. Walk from the last digit: a digit < 9 just increments and you are
 *    done.
 * 3. Digits equal to 9 become 0 and carry on; if every digit was 9, you
 *    need a new array one longer starting with 1.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(1) (O(n) when the length grows)
 *
 * Run: java PlusOne.java
 */
public class PlusOne {

    // ================= YOUR SOLUTION =================
    static int[] plusOne(int[] digits) {
        // TODO: write your solution here
        return new int[0];
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", plusOne(new int[]{1, 2, 3}), new int[]{1, 2, 4});
        check("Example 2", plusOne(new int[]{4, 3, 2, 1}), new int[]{4, 3, 2, 2});
        check("Example 3", plusOne(new int[]{9}), new int[]{1, 0});
        check("Edge 1", plusOne(new int[]{9, 9, 9}), new int[]{1, 0, 0, 0});
        check("Edge 2", plusOne(new int[]{1, 9}), new int[]{2, 0});
        check("Edge 3", plusOne(new int[]{8, 9, 9}), new int[]{9, 0, 0});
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
