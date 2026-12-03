package class01_syntax_basics_control_flow.s7_loops;

/**
 * LoopsDemo — for, for-each, while, do-while, with invariants and common bugs.
 */
public class LoopsDemo {

    public static void main(String[] args) {

        System.out.println("--- for: sum with an invariant ---");
        int[] scores = {80, 95, 70};
        int sum = 0;                                   // invariant: sum = scores[0..i-1]
        for (int i = 0; i < scores.length; i++) {      // '<', never '<='
            sum += scores[i];
        }
        System.out.println("sum = " + sum + ", avg = " + (double) sum / scores.length); // 245, 81.666...

        System.out.println("\n--- for-each when the index isn't needed ---");
        String[] names = {"Alice", "Bob", "Charlie"};
        for (String name : names) {
            System.out.println("Hello, " + name);
        }

        System.out.println("\n--- for-each gives a copy of each element's value ---");
        int[] xp = {10, 20, 30};
        for (int v : xp) {
            v = v * 2;                                 // changes only the local copy
        }
        System.out.println(java.util.Arrays.toString(xp));    // [10, 20, 30]
        for (int i = 0; i < xp.length; i++) {          // need an index to write back
            xp[i] = xp[i] * 2;
        }
        System.out.println(java.util.Arrays.toString(xp));    // [20, 40, 60]

        System.out.println("\n--- while: may run zero times ---");
        int balance = 1000;
        int years = 0;
        while (balance < 1500) {                       // compound growth at 10%
            balance += balance / 10;
            years++;
        }
        System.out.println("Reached " + balance + " after " + years + " years"); // 1610 after 5 years

        System.out.println("\n--- do-while: runs at least once ---");
        int attempts = 0;
        do {
            attempts++;
            System.out.println("PIN attempt #" + attempts);
        } while (attempts < 3);

        System.out.println("\n--- while(true) with a real exit ---");
        int n = 1;
        while (true) {
            n *= 2;
            if (n > 100) break;
        }
        System.out.println("first power of two > 100: " + n);   // 128

        System.out.println("\n--- Off-by-one on purpose ---");
        try {
            for (int i = 0; i <= scores.length; i++) {          // BUG: <=
                sum += scores[i];
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught: " + e.getMessage());     // Index 3 out of bounds for length 3
        }
    }
}
