package class01_syntax_basics_control_flow.s6_control_flow;

/**
 * IfElseDemo — branching, ordering of conditions, and guard clauses.
 */
public class IfElseDemo {

    static String grade(int score) {
        if (score >= 90) return "A";       // most specific first
        else if (score >= 75) return "B";
        else if (score >= 60) return "C";
        else return "F";
    }

    // Guard clauses: reject bad cases early, keep the happy path flat.
    static String withdraw(int balance, int amount) {
        if (amount <= 0)       return "Invalid amount";
        if (amount > balance)  return "Insufficient balance";
        return "OK, remaining " + (balance - amount);
    }

    public static void main(String[] args) {
        System.out.println(grade(95));            // A
        System.out.println(grade(82));            // B
        System.out.println(grade(40));            // F

        System.out.println(withdraw(500, 800));   // Insufficient balance
        System.out.println(withdraw(500, -5));    // Invalid amount
        System.out.println(withdraw(500, 200));   // OK, remaining 300

        // Order matters: this ladder is WRONG on purpose — 95 matches the first branch.
        int score = 95;
        String broken;
        if (score >= 60)      broken = "C";
        else if (score >= 90) broken = "A";       // never reached for 95
        else                  broken = "F";
        System.out.println("broken ladder says " + broken + " for 95");   // C
    }
}
