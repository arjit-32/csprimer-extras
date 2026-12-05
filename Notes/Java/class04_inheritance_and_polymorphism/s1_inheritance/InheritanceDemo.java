package class04_inheritance_and_polymorphism.s1_inheritance;

/** Inheritance basics, a legitimate hierarchy, and an LSP violation with the composition fix. */
public class InheritanceDemo {

    // ---- Legitimate is-a hierarchy (single, multilevel, hierarchical) ----
    static class BankAccount {
        private double balance;                       // private: exists in child objects, not accessible
        BankAccount(double opening) { this.balance = opening; }
        void deposit(double amt)    { balance += amt; }
        double getBalance()         { return balance; }
        @Override public String toString() { return getClass().getSimpleName() + "[" + balance + "]"; }
    }

    static class SavingsAccount extends BankAccount {          // single
        SavingsAccount(double opening) { super(opening); }     // constructors are not inherited
        void addInterest(double rate)  { deposit(getBalance() * rate); }
    }

    static class StudentSavingsAccount extends SavingsAccount { // multilevel
        StudentSavingsAccount(double opening) { super(opening); }
    }

    static class CurrentAccount extends BankAccount {          // hierarchical (sibling of Savings)
        CurrentAccount(double opening) { super(opening); }
    }

    // ---- LSP violation: Square is NOT substitutable for Rectangle ----
    static class Rectangle {
        protected int w, h;
        void setWidth(int w)  { this.w = w; }
        void setHeight(int h) { this.h = h; }
        int area()            { return w * h; }
    }
    static class Square extends Rectangle {
        @Override void setWidth(int w)  { this.w = w; this.h = w; }
        @Override void setHeight(int h) { this.w = h; this.h = h; }
    }

    static int stretchAndMeasure(Rectangle r) {   // written against Rectangle's contract
        r.setWidth(5);
        r.setHeight(4);
        return r.area();                          // caller expects 20
    }

    // ---- Composition alternative: reuse without claiming "is-a" ----
    static class Stack<T> {
        private final java.util.Deque<T> items = new java.util.ArrayDeque<>();
        void push(T t) { items.push(t); }
        T pop()        { return items.pop(); }
    }

    public static void main(String[] args) {
        SavingsAccount s = new StudentSavingsAccount(1000);
        s.addInterest(0.05);
        System.out.println(s);                    // StudentSavingsAccount[1050.0]
        System.out.println(s instanceof BankAccount);        // true
        System.out.println(s.toString().length() > 0
                && s.hashCode() == System.identityHashCode(s)); // true (Object.hashCode inherited)

        System.out.println(stretchAndMeasure(new Rectangle())); // 20
        System.out.println(stretchAndMeasure(new Square()));    // 16  <-- surprise! LSP broken

        Stack<String> st = new Stack<>();
        st.push("a"); st.push("b");
        System.out.println(st.pop());             // b
    }
}
