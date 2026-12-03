package class01_syntax_basics_control_flow.s5_operators;

/**
 * OperatorsDemo — the operator behaviours that cause bugs.
 */
public class OperatorsDemo {

    static class Learner {
        int xp;
        Learner(int xp) { this.xp = xp; }
    }

    public static void main(String[] args) {

        System.out.println("--- Integer vs floating division ---");
        System.out.println("10 / 3     = " + (10 / 3));        // 3
        System.out.println("-7 / 2     = " + (-7 / 2));        // -3
        System.out.println("-7 % 2     = " + (-7 % 2));        // -1  (sign follows dividend)
        System.out.println("5.0 / 0    = " + (5.0 / 0));       // Infinity
        System.out.println("0.0 / 0    = " + (0.0 / 0));       // NaN
        double nan = 0.0 / 0;
        System.out.println("NaN == NaN = " + (nan == nan) + ", isNaN = " + Double.isNaN(nan)); // false, true
        try {
            System.out.println(5 / 0);
        } catch (ArithmeticException e) {
            System.out.println("5 / 0 -> " + e.getMessage()); // / by zero
        }

        System.out.println("\n--- Overflow ---");
        System.out.println(Integer.MAX_VALUE + 1);             // -2147483648

        System.out.println("\n--- == on references vs values ---");
        int a = 5, b = 5;
        Learner l1 = new Learner(10), l2 = new Learner(10);
        System.out.println("a == b   : " + (a == b));          // true
        System.out.println("l1 == l2 : " + (l1 == l2));        // false: different objects
        System.out.println("0.1+0.2 == 0.3 : " + (0.1 + 0.2 == 0.3));  // false

        System.out.println("\n--- Short-circuit as a safety guard ---");
        Learner nobody = null;
        if (nobody != null && nobody.xp > 100) {               // right side never runs
            System.out.println("top performer");
        } else {
            System.out.println("guard prevented NullPointerException");
        }
        int total = 100, count = 0;
        System.out.println("safe average check: " + (count != 0 && total / count > 50)); // false

        int y = 0;
        boolean r1 = (a > 100) && (++y > 0);                   // ++y is skipped!
        System.out.println("y after && : " + y + " (r1=" + r1 + ")");   // 0
        boolean r2 = (a > 100) & (++y > 0);                    // non-short-circuit: runs both
        System.out.println("y after &  : " + y + " (r2=" + r2 + ")");   // 1

        System.out.println("\n--- Prefix / postfix ---");
        int i = 5;
        System.out.println("i++ -> " + i++ + ", then i = " + i);   // 5, 6
        System.out.println("++i -> " + ++i);                       // 7
        int k = 5;
        k = k++;
        System.out.println("k = k++  gives " + k);                 // 5 (!)
        int x1 = 10, y1 = 5;
        int result = ++x1 + y1++;                                  // 11 + 5
        System.out.println("++x1 + y1++ = " + result + " (x1=" + x1 + ", y1=" + y1 + ")"); // 16 (11, 6)

        System.out.println("\n--- Compound assignment & ternary ---");
        int score = 50;
        score += 10;
        score -= 5;
        System.out.println("score = " + score);                    // 55
        int whole = 10;
        whole *= 1.5;                                              // (int)(10 * 1.5)
        System.out.println("10 *= 1.5 -> " + whole);               // 15
        String status = score >= 100 ? "Top" : "Learning";
        System.out.println("status = " + status);                  // Learning
    }
}
