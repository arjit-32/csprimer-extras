package class01_syntax_basics_control_flow.s3_variables_scope;

/**
 * VariableScopeDemo — static vs instance vs local, shadowing, block scope.
 */
public class VariableScopeDemo {

    // STATIC: one copy for the whole class.
    static int totalLearners = 0;

    // INSTANCE: one copy per object, defaults to null / 0.
    String name;
    int xp;

    VariableScopeDemo(String name, int xp) {
        this.name = name;      // 'this.name' is the field, 'name' is the parameter
        this.xp = xp;
        totalLearners++;
    }

    // The classic shadowing bug, shown on purpose.
    void brokenRename(String name) {
        name = name;           // assigns the parameter to itself; the field is untouched
    }

    void printInfo() {
        String label = "Learner";               // LOCAL: dies when the method returns
        System.out.println(label + ": " + name + " | XP: " + xp);
    }

    public static void main(String[] args) {
        VariableScopeDemo alice = new VariableScopeDemo("Alice", 120);
        VariableScopeDemo bob   = new VariableScopeDemo("Bob", 95);
        alice.printInfo();                       // Learner: Alice | XP: 120
        bob.printInfo();                         // Learner: Bob | XP: 95

        // Static: shared. Access through the class name.
        System.out.println("Total: " + VariableScopeDemo.totalLearners);   // 2

        // Instance: independent.
        bob.name = "Robert";
        System.out.println(alice.name + " / " + bob.name);                 // Alice / Robert

        // Shadowing bug
        alice.brokenRename("Zed");
        System.out.println("after brokenRename: " + alice.name);           // Alice (unchanged!)

        // Block scope: 'i' exists only inside the loop.
        for (int i = 0; i < 2; i++) {
            int squared = i * i;                 // re-created each iteration
            System.out.println("i=" + i + " squared=" + squared);
        }
        // System.out.println(i);                // compile error: cannot find symbol

        // Defaults apply to fields, not locals.
        VariableScopeDemo blank = new VariableScopeDemo(null, 0);
        System.out.println("blank.name = " + blank.name + ", xp = " + blank.xp);  // null, 0
        int local;
        // System.out.println(local);            // compile error: might not have been initialized
        local = 1;
        System.out.println("local = " + local);
    }
}
