package class01_syntax_basics_control_flow.s9_oop_intro;

/**
 * OopIntroDemo — from parallel arrays to a class, and why behaviour belongs with data.
 */
public class OopIntroDemo {

    // Before: parallel arrays. Nothing stops them drifting apart or holding invalid data.
    static String[] names = {"Alice", "Bob"};
    static int[]    xps   = {150, 80};

    // After: one type that owns its data and its rules.
    static class Learner {
        private final String name;
        private int xp;

        Learner(String name, int xp) {
            this.name = name;
            this.xp = Math.max(0, xp);              // invariant: xp is never negative
        }

        void addXp(int n) {                         // behaviour that protects the invariant
            if (n > 0) xp += n;
        }

        boolean isTopPerformer() { return xp >= 100; }

        @Override
        public String toString() { return name + " (xp=" + xp + ")"; }
    }

    public static void main(String[] args) {
        xps[0] = -999;                              // arrays happily accept nonsense
        System.out.println("parallel arrays: " + names[0] + " has xp " + xps[0]);

        Learner alice = new Learner("Alice", 150);
        Learner bob   = new Learner("Bob", 80);
        alice.addXp(-50);                           // ignored: rule enforced in one place
        bob.addXp(30);
        System.out.println(alice + " top? " + alice.isTopPerformer());   // Alice (xp=150) top? true
        System.out.println(bob   + " top? " + bob.isTopPerformer());     // Bob (xp=110) top? true

        Learner alias = alice;                      // two handles, one object
        alias.addXp(10);
        System.out.println(alice);                  // Alice (xp=160)
    }
}
