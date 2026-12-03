package class02_jvm_architecture_and_exceptions.s5_linking_phase;

/**
 * LinkingPhaseDemo — observing the Preparation defaults before Initialization assigns real values.
 *
 * Expected output:
 *   [static init] reading before assignment: catalogSize=0 label=null active=false
 *   after init : catalogSize=250 label=SUMMER active=true
 *   Resolution : System.out is bound lazily; this prints fine.
 *
 * Why this works: Preparation set the three statics to 0/null/false. The static block below runs
 * during Initialization *before* the field initialisers further down, so it still sees those defaults.
 */
public class LinkingPhaseDemo {

    static {
        // Runs first (textual order). The fields below are declared later, so they still hold
        // their Preparation defaults here. (Legal because we only READ them by simple name
        // in a statement, not in an initializer expression of another field.)
        System.out.println("[static init] reading before assignment: catalogSize="
                + LinkingPhaseDemo.catalogSize + " label=" + LinkingPhaseDemo.label
                + " active=" + LinkingPhaseDemo.active);
    }

    static int catalogSize = 250;      // Preparation: 0   -> Initialization: 250
    static String label = "SUMMER";    // Preparation: null -> Initialization: "SUMMER"
    static boolean active = true;      // Preparation: false -> Initialization: true

    public static void main(String[] args) {
        System.out.println("after init : catalogSize=" + catalogSize + " label=" + label + " active=" + active);

        // Verification: the JVM already proved this class's bytecode type-safe before main ran.
        // A tampered .class would have failed with java.lang.VerifyError instead.

        // Resolution: "java/lang/System.out" is a symbolic reference resolved on first use.
        System.out.println("Resolution : System.out is bound lazily; this prints fine.");
    }
}
