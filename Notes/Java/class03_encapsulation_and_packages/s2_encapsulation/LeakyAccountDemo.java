package class03_encapsulation_and_packages.s2_encapsulation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Representation leaks: a private field whose getter returns the REFERENCE to a mutable
 * object is effectively public. Fix with defensive copies / unmodifiable views / immutable types.
 */
public class LeakyAccountDemo {

    /** BROKEN: getter hands out the internal list; constructor keeps the caller's list. */
    static class LeakyPortfolio {
        private final List<String> holdings;
        LeakyPortfolio(List<String> holdings) { this.holdings = holdings; }   // aliasing in
        List<String> getHoldings() { return holdings; }                       // aliasing out
    }

    /** FIXED: copy on the way in, copy (or view) on the way out. */
    static class SafePortfolio {
        private final List<String> holdings;
        SafePortfolio(List<String> holdings) { this.holdings = new ArrayList<>(holdings); }
        List<String> getHoldings() { return Collections.unmodifiableList(holdings); }
    }

    /** Same trap with arrays: arrays are always mutable, even when the field is final. */
    static class Pin {
        private final int[] digits;
        Pin(int[] digits) { this.digits = digits.clone(); }
        int[] getDigits() { return digits.clone(); }   // return a copy
    }

    public static void main(String[] args) {
        List<String> mine = new ArrayList<>(List.of("INFY", "TCS"));

        LeakyPortfolio leaky = new LeakyPortfolio(mine);
        mine.add("HACKED-1");                           // caller mutates its own list...
        leaky.getHoldings().clear();                    // ...and a getter user wipes our state
        System.out.println("Leaky : " + leaky.getHoldings());   // Leaky : []

        mine = new ArrayList<>(List.of("INFY", "TCS"));
        SafePortfolio safe = new SafePortfolio(mine);
        mine.add("HACKED-1");                           // does not affect safe (it has its own copy)
        try {
            safe.getHoldings().clear();
        } catch (UnsupportedOperationException e) {
            System.out.println("Safe  : clear() rejected");      // Safe  : clear() rejected
        }
        System.out.println("Safe  : " + safe.getHoldings());     // Safe  : [INFY, TCS]

        Pin pin = new Pin(new int[]{1, 2, 3, 4});
        pin.getDigits()[0] = 9;                         // modifies a copy only
        System.out.println("Pin   : " + Arrays.toString(pin.getDigits())); // Pin   : [1, 2, 3, 4]
    }
}
