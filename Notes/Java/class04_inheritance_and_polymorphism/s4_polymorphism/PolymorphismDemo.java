package class04_inheritance_and_polymorphism.s4_polymorphism;

import java.util.List;

/** Runtime polymorphism with a payment example; dispatch rules; casting. */
public class PolymorphismDemo {

    static abstract class PaymentMethod {
        String label = "generic";                          // fields are NOT polymorphic
        abstract void pay(double amount);
        PaymentMethod copy() { return this; }
        static String kind() { return "PaymentMethod"; }   // static: hidden, not overridden
    }

    static class UpiPayment extends PaymentMethod {
        String label = "upi";
        @Override void pay(double amount) { System.out.println("UPI paid " + amount); }
        @Override UpiPayment copy() { return new UpiPayment(); }   // covariant return
        static String kind() { return "UpiPayment"; }
        void scanQr() { System.out.println("scanning QR"); }
    }

    static class CardPayment extends PaymentMethod {
        boolean credit = true;
        @Override void pay(double amount) {
            double fee = credit ? amount * 0.02 : 0;
            System.out.println("Card paid " + amount + " (fee " + fee + ")");
        }
    }

    static class WalletPayment extends PaymentMethod {
        @Override void pay(double amount) { System.out.println("Wallet paid " + amount); }
    }

    public static void main(String[] args) {
        // One loop, any number of payment types - no if/else chain.
        List<PaymentMethod> methods = List.of(new UpiPayment(), new CardPayment(), new WalletPayment());
        for (PaymentMethod m : methods) m.pay(1000);
        // UPI paid 1000.0
        // Card paid 1000.0 (fee 20.0)
        // Wallet paid 1000.0

        PaymentMethod pm = new UpiPayment();
        // pm.scanQr();                       // compile error: reference type has no scanQr()
        System.out.println(pm.label);         // generic   (field: reference type)
        System.out.println(pm.kind());        // PaymentMethod (static: reference type)
        ((UpiPayment) pm).scanQr();           // downcast OK: scanning QR

        // Pattern matching for instanceof (Java 16+)
        for (PaymentMethod m : methods) {
            if (m instanceof CardPayment card && card.credit) {
                System.out.println("credit card found");     // printed once
            }
        }

        try {
            CardPayment bad = (CardPayment) pm;              // actual object is UpiPayment
        } catch (ClassCastException e) {
            System.out.println("ClassCastException");        // ClassCastException
        }
    }
}
