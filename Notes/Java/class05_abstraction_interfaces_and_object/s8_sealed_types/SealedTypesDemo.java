package class05_abstraction_interfaces_and_object.s8_sealed_types;

/**
 * SealedTypesDemo — Demonstrates Java 17+ Sealed Classes and Interfaces.
 */
public class SealedTypesDemo {

    // Sealed Interface: Permitted implementations are strictly controlled
    public sealed interface LoanApplication permits PersonalLoan, HomeLoan, CustomLoan {}

    // 1. final subclass: cannot be extended further
    public static final class PersonalLoan implements LoanApplication {
        private final double creditScore;
        public PersonalLoan(double creditScore) { this.creditScore = creditScore; }
        public double getCreditScore() { return creditScore; }
    }

    // 2. sealed subclass: continues restricted inheritance
    public static sealed class HomeLoan implements LoanApplication permits JumboHomeLoan {
        private final double propertyValue;
        public HomeLoan(double propertyValue) { this.propertyValue = propertyValue; }
        public double getPropertyValue() { return propertyValue; }
    }

    public static final class JumboHomeLoan extends HomeLoan {
        public JumboHomeLoan(double propertyValue) { super(propertyValue); }
    }

    // 3. non-sealed subclass: breaks out of sealing; open for any extension
    public static non-sealed class CustomLoan implements LoanApplication {
        private final String customTerms;
        public CustomLoan(String terms) { this.customTerms = terms; }
        public String getCustomTerms() { return customTerms; }
    }

    public static void main(String[] args) {
        System.out.println("=== Sealed Classes & Controlled Inheritance ===");

        LoanApplication loan1 = new PersonalLoan(780);
        LoanApplication loan2 = new JumboHomeLoan(1_200_000);
        LoanApplication loan3 = new CustomLoan("Collateralized crypto backed");

        LoanApplication[] loans = { loan1, loan2, loan3 };
        for (LoanApplication l : loans) {
            System.out.println("Processing loan type: " + l.getClass().getSimpleName());
        }
    }
}
