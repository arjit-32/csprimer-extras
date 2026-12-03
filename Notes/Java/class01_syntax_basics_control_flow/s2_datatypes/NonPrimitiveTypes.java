package class01_syntax_basics_control_flow.s2_datatypes;

import java.util.Arrays;

/**
 * NonPrimitiveTypes — references, null, and pass-by-value.
 *
 *   Learner a = new Learner("Asha");     a ──▶ [ Learner{name="Asha"} ]
 *   Learner b = a;                       b ──┘   (same object, two handles)
 */
public class NonPrimitiveTypes {

    static class Learner {
        String name;
        Learner(String name) { this.name = name; }
    }

    // Caller's object is mutated: both variables point at the same heap object.
    static void rename(Learner l) { l.name = "Zed"; }

    // Only the local copy of the handle is re-pointed; the caller is unaffected.
    static void replace(Learner l) { l = new Learner("Q"); }

    // Primitives: a copy of the value, so swapping is impossible.
    static void swap(int x, int y) { int t = x; x = y; y = t; }

    public static void main(String[] args) {

        Learner a = new Learner("Asha");
        Learner b = a;                       // copies the HANDLE, not the object
        b.name = "Bina";
        System.out.println("a.name = " + a.name);        // Bina  (shared object)
        System.out.println("a == b : " + (a == b));      // true  (same handle)

        Learner c = new Learner("Bina");
        System.out.println("a == c : " + (a == c));      // false (equal data, different objects)

        rename(a);
        System.out.println("after rename : " + a.name);  // Zed
        replace(a);
        System.out.println("after replace: " + a.name);  // Zed — unchanged!

        int p = 1, q = 2;
        swap(p, q);
        System.out.println("after swap: " + p + ", " + q); // 1, 2 — unchanged

        // null: a reference that points nowhere
        Learner ghost = null;
        try {
            System.out.println(ghost.name);
        } catch (NullPointerException e) {
            System.out.println("NPE: dereferenced null");
        }

        // Arrays are objects too
        int[] scores = {95, 88, 72, 100};
        System.out.println(Arrays.toString(scores) + " length=" + scores.length);
    }
}
