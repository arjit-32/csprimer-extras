import java.util.*;

/**
 * Find Median from Data Stream                          [Hard]
 * Category : Heap / Priority Queue
 * Pattern  : Two heaps: max-heap for the lower half, min-heap for the upper half
 *
 * ---------------------------------------------------------------
 * PROBLEM
 * ---------------------------------------------------------------
 * Design MedianFinder, which receives integers one by one via
 * addNum(num) and can report the median of everything seen so far with
 * findMedian(). The median is the middle value of the sorted data, or
 * the average of the two middle values when the count is even.
 *
 * ---------------------------------------------------------------
 * EXAMPLES
 * ---------------------------------------------------------------
 * Example 1
 *   Input : addNum(1); addNum(2); findMedian(); addNum(3); findMedian()
 *   Output: 1.5, then 2.0
 *
 * ---------------------------------------------------------------
 * CONSTRAINTS
 * ---------------------------------------------------------------
 * -10^5 <= num <= 10^5
 * findMedian is only called when at least one number was added
 * At most 5 * 10^4 calls in total
 *
 * ---------------------------------------------------------------
 * HINTS
 * ---------------------------------------------------------------
 * 1. Keeping a sorted list and inserting is O(n) per add.
 * 2. The median only depends on the two middle elements.
 * 3. Split the data into a max-heap (lower half) and a min-heap (upper half) and keep their sizes within 1 of each other.
 *
 * ---------------------------------------------------------------
 * TARGET COMPLEXITY
 * ---------------------------------------------------------------
 * Time: O(log n) addNum, O(1) findMedian    Space: O(n)
 *
 * Run: java FindMedianFromDataStream.java
 */
public class FindMedianFromDataStream {

    // ================= YOUR SOLUTION =================
    static class MedianFinder {
        MedianFinder() {
            // TODO: write your solution here
        }

        void addNum(int num) {
            // TODO: write your solution here
        }

        double findMedian() {
            // TODO: write your solution here
            return 0.0;
        }
    }

    // ================= TESTS =================
    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(2);
        check("findMedian()", mf.findMedian(), 1.5);
        mf.addNum(3);
        check("findMedian()", mf.findMedian(), 2.0);
        mf.addNum(-5);
        check("findMedian()", mf.findMedian(), 1.5);
        mf.addNum(10);
        mf.addNum(10);
        check("findMedian()", mf.findMedian(), 2.5);

        MedianFinder m2 = new MedianFinder();
        m2.addNum(5);
        check("findMedian()", m2.findMedian(), 5.0);
        m2.addNum(5);
        check("findMedian()", m2.findMedian(), 5.0);
        m2.addNum(-100000);
        check("findMedian()", m2.findMedian(), 5.0);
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
