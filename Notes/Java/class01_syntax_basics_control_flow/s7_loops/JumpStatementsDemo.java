package class01_syntax_basics_control_flow.s7_loops;

/**
 * JumpStatementsDemo — break, continue, labeled break, return.
 */
public class JumpStatementsDemo {

    public static void main(String[] args) {

        System.out.println("--- break: find first even number ---");
        int[] numbers = {1, 3, 7, 4, 9, 12};
        for (int n : numbers) {
            if (n % 2 == 0) {
                System.out.println("Found even number: " + n);   // 4
                break;
            }
        }

        System.out.println("\n--- continue: skip odd numbers ---");
        for (int i = 1; i <= 8; i++) {
            if (i % 2 != 0) continue;
            System.out.print(i + " ");                          // 2 4 6 8
        }
        System.out.println();

        System.out.println("\n--- labeled break: leave nested loops ---");
        boolean[][] taken = {
            {true,  true,  false},
            {true,  false, false},
        };
        String firstFree = "none";
        search:
        for (int row = 0; row < taken.length; row++) {
            for (int col = 0; col < taken[row].length; col++) {
                if (!taken[row][col]) {
                    firstFree = "row " + row + ", seat " + col;
                    break search;                               // plain 'break' would only exit the inner loop
                }
            }
        }
        System.out.println("First free seat: " + firstFree);     // row 0, seat 2

        System.out.println("\n--- return: early exit ---");
        System.out.println(discountLabel(850));                   // Premium — 20% off
        System.out.println(discountLabel(450));                   // Standard — no discount
    }

    static String discountLabel(int price) {
        if (price > 500) return "Premium — 20% off";
        return "Standard — no discount";
    }
}
