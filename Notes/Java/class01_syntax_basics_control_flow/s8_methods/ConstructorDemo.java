package class01_syntax_basics_control_flow.s8_methods;

/**
 * ConstructorDemo — default constructor, chaining, validation, copy, shared references.
 */
public class ConstructorDemo {

    static class Learner {
        String name;
        int xp;
        Car car;                           // a reference field: defaults to null

        // Writing ANY constructor removes the free default one, so we declare it ourselves.
        Learner() {
            this("Unknown", 0);            // chaining: one place does the real work
            System.out.println("  no-arg constructor finished");
        }

        Learner(String name, int xp) {
            if (xp < 0) throw new IllegalArgumentException("xp must be >= 0");
            this.name = name;
            this.xp = xp;
            System.out.println("  full constructor: " + name);
        }

        // Copy constructor: independent Learner, but the Car is SHARED (shallow copy).
        Learner(Learner other) {
            this(other.name, other.xp);
            this.car = other.car;
        }

        void display() {
            System.out.println("  " + name + " | xp=" + xp + " | car=" + car);
        }
    }

    // A class with no constructors gets a free default one.
    static class Plain { int n; }

    public static void main(String[] args) {
        System.out.println("new Plain().n = " + new Plain().n);   // 0 — fields start zeroed

        System.out.println("-- chaining --");
        new Learner().display();                                   // Unknown | xp=0 | car=null

        System.out.println("-- validation --");
        try {
            new Learner("Bad", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("  rejected: " + e.getMessage());
        }

        System.out.println("-- reference copy vs object copy --");
        Learner l2 = new Learner("Alice", 120);
        l2.car = new Car("Nano");
        Learner alias = l2;                       // same object, two handles
        Learner copy  = new Learner(l2);          // new object

        alias.name = "Alicia";
        copy.name  = "Copy";
        l2.display();                             // Alicia — alias changed it
        copy.display();                           // Copy

        copy.car.accelerate(40);                  // shallow: both Learners share ONE Car
        l2.display();                             // car=Nano @ 40 km/h
        System.out.println("Cars built: " + Car.carsBuilt);   // 1
        Car.test();
    }
}
