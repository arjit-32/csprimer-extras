package class02_jvm_architecture_and_exceptions.s8_jit_vs_interpreter;

/**
 * JitVsInterpreterDemo — watch the same work get faster as the JIT kicks in.
 *
 * Typical output (numbers vary; the SHAPE matters — round 1 slowest, later rounds much faster):
 *   round 1: 41.3 ms
 *   round 2: 12.8 ms
 *   round 3:  6.1 ms
 *   ...
 *
 * Compare:
 *   java -Xint  ...JitVsInterpreterDemo      -> every round slow and flat (no JIT)
 *   java -XX:+PrintCompilation ...           -> see priceWithTax / checksum being compiled
 *
 * NOTE: this is a teaching demo, NOT a valid benchmark (use JMH for real measurements).
 */
public class JitVsInterpreterDemo {

    // Small, frequently called -> becomes hot, gets inlined into the loop by C2
    static double priceWithTax(double base) {
        return base * 1.18;
    }

    static double checksum(int items) {
        double sum = 0;
        for (int i = 0; i < items; i++) {
            sum += priceWithTax(i % 500);
        }
        return sum;          // return it so the JIT can't throw the work away
    }

    public static void main(String[] args) {
        double blackhole = 0;
        for (int round = 1; round <= 8; round++) {
            long start = System.nanoTime();
            blackhole += checksum(3_000_000);
            long micros = (System.nanoTime() - start) / 1_000;
            System.out.printf("round %d: %.1f ms%n", round, micros / 1000.0);
        }
        System.out.println("(ignore) " + blackhole);   // keeps the result observable
    }
}
