package class01_syntax_basics_control_flow.s6_control_flow;

/**
 * SwitchDemo — classic switch (fall-through), then the modern arrow/expression form.
 */
public class SwitchDemo {

    public static void main(String[] args) {

        System.out.println("--- Classic: intentional grouping of labels ---");
        String day = "SAT";
        switch (day) {
            case "SAT":
            case "SUN":
                System.out.println(day + " is a weekend");   // reached for SAT and SUN
                break;
            default:
                System.out.println(day + " is a weekday");
        }

        System.out.println("\n--- Classic: accidental fall-through ---");
        int step = 1;
        switch (step) {
            case 1: System.out.println("Case 1");            // prints
            case 2: System.out.println("Case 2");            // ALSO prints (no break)
            case 3: System.out.println("Case 3"); break;     // and this, then stops
            case 4: System.out.println("Case 4");            // not reached
        }

        System.out.println("\n--- Modern switch expression ---");
        String type = switch (day) {
            case "SAT", "SUN" -> "weekend";
            case "MON", "TUE", "WED", "THU", "FRI" -> "weekday";
            default -> throw new IllegalArgumentException("Unknown day: " + day);
        };
        System.out.println(day + " -> " + type);             // SAT -> weekend

        String plan = "PRO";
        int fee = switch (plan) {
            case "PRO" -> {
                int base = 100;                              // a block needs 'yield'
                yield base + 20;
            }
            case "FREE" -> 0;
            default -> 50;
        };
        System.out.println(plan + " fee = " + fee);          // 120

        System.out.println("\n--- switch on null throws ---");
        String missing = null;
        try {
            switch (missing) {
                case "A" -> System.out.println("A");
                default -> System.out.println("other");
            }
        } catch (NullPointerException e) {
            System.out.println("NullPointerException: guard null before switch");
        }
    }
}
