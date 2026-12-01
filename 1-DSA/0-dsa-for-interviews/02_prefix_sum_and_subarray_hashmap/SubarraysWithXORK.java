import java.util.*;

/**
 * Subarrays with XOR K                                  [Medium]
 * Category : Prefix Sum & Subarray HashMap
 * Pattern  : Prefix XOR + HashMap of counts
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Given an integer array nums and an integer k, return the number of
 * contiguous subarrays whose bitwise XOR equals k.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : nums = [4, 2, 2, 6, 4], k = 6
 *   Output: 4
 *   Why   : [4,2], [4,2,2,6,4], [2,2,6], [6].
 *
 * Example 2
 *   Input : nums = [5, 6, 7, 8, 9], k = 5
 *   Output: 2
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * 1 <= nums.length <= 10^5
 * 0 <= nums[i] <= 10^6
 * 0 <= k <= 10^6
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. XOR over every subarray is O(n^2).
 * 2. xor(i..j) = prefix[j] ^ prefix[i-1], so you need an earlier prefix equal to prefix[j] ^ k.
 * 3. Same idea as Subarray Sum Equals K with XOR: HashMap prefixXor -> count, seeded with {0: 1}.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(n)    Space: O(n)
 *
 * Run: java SubarraysWithXORK.java
 */
public class SubarraysWithXORK {

    // ================= YOUR SOLUTION =================
    static int subarraysWithXorK(int[] nums, int k) {
        // TODO: write your solution here
        return 0;
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        check("Example 1", subarraysWithXorK(new int[]{4, 2, 2, 6, 4}, 6), 4);
        check("Example 2", subarraysWithXorK(new int[]{5, 6, 7, 8, 9}, 5), 2);
        check("k = 0", subarraysWithXorK(new int[]{1, 1, 1}, 0), 2);
        check("Single match", subarraysWithXorK(new int[]{3}, 3), 1);
        check("Single no match", subarraysWithXorK(new int[]{3}, 4), 0);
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
