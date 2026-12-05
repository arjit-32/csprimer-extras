package class03_encapsulation_and_packages.s2_encapsulation;

/**
 * Strongest encapsulation: immutability. final fields, no setters, "mutators" return a new object.
 * Immutable objects are automatically thread-safe, safe to share, and safe as map keys.
 * (Java 16+ `record Money(String currency, long minorUnits)` generates most of this for you.)
 */
public final class ImmutableMoneyDemo {

    static final class Money {
        private final String currency;
        private final long minorUnits;     // paise/cents: avoid double for money

        Money(String currency, long minorUnits) {
            if (currency == null || currency.length() != 3) {
                throw new IllegalArgumentException("Currency must be a 3-letter code");
            }
            this.currency = currency;
            this.minorUnits = minorUnits;
        }

        Money plus(Money other) {
            if (!currency.equals(other.currency)) {
                throw new IllegalArgumentException("Currency mismatch");
            }
            return new Money(currency, minorUnits + other.minorUnits);   // NEW object
        }

        @Override public String toString() {
            return currency + " " + minorUnits / 100 + "." + String.format("%02d", minorUnits % 100);
        }
    }

    public static void main(String[] args) {
        Money price = new Money("INR", 49_900);
        Money tax   = new Money("INR", 8_982);
        Money total = price.plus(tax);
        System.out.println(price);   // INR 499.00   (unchanged: plus() did not mutate it)
        System.out.println(total);   // INR 588.82
    }
}
