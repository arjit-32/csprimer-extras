package class01_syntax_basics_control_flow.s8_methods;

/**
 * MethodsDemo — parameters, return values, pass-by-value, overloading, static vs instance.
 */
public class MethodsDemo {

    static class Learner {
        String name;
        int xp;
        Learner(String name, int xp) { this.name = name; this.xp = xp; }

        void addXp(int n) { xp += n; }                       // instance: uses this.xp
        static boolean isValidAge(int age) {                 // static: needs no object
            return age >= 18 && age <= 100;
        }
    }

    // --- pass-by-value ---
    static void bonusPrimitive(int xp)       { xp += 10; }
    static void bonusObject(Learner l)       { l.xp += 10; }
    static void bonusReassign(Learner l)     { l = new Learner("Other", 999); }

    // --- overloading: same name, different parameter lists ---
    static double area(double radius)                { return Math.PI * radius * radius; }
    static double area(double width, double height)  { return width * height; }

    // --- varargs is an array in disguise ---
    static int total(int... values) {
        int sum = 0;
        for (int v : values) sum += v;
        return sum;
    }

    public static void main(String[] args) {
        int xp = 100;
        bonusPrimitive(xp);
        System.out.println("primitive after call: " + xp);        // 100

        Learner asha = new Learner("Asha", 100);
        bonusObject(asha);
        System.out.println("object after mutate:  " + asha.xp);   // 110
        bonusReassign(asha);
        System.out.println("object after reassign:" + asha.name + " " + asha.xp); // Asha 110

        System.out.printf("circle  %.2f%n", area(2.0));           // 12.57
        System.out.printf("rect    %.2f%n", area(2.0, 3.0));      // 6.00
        System.out.println("total = " + total(1, 2, 3) + ", empty = " + total()); // 6, 0

        asha.addXp(5);                                            // instance: needs an object
        System.out.println(Learner.isValidAge(17) + " " + Learner.isValidAge(30)); // false true
    }
}
