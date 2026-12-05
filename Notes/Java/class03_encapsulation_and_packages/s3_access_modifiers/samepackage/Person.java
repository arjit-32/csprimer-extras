package class03_encapsulation_and_packages.s3_access_modifiers.samepackage;

public class Person {

    // PRIVATE - only accessible within this class
    private String secret = "I am afraid of spiders";

    // DEFAULT (no modifier) - accessible within the same package only
    String nickname = "Rocky";

    // PUBLIC - accessible from anywhere
    public String name = "Rahul";

    // Private method
    private void think() {
        // Can access everything here (same class)
        System.out.println(name + " is thinking about: " + secret);
    }

    // Default method
    void greetCasually() {
        System.out.println("Hey! Call me " + nickname);
    }

    // Public method
    public void introduce() {
        System.out.println("Hello, my name is " + name);
        // Can call private method from within the same class
        think();
    }

    // Access control is per CLASS, not per object: code inside Person may read the
    // private fields of ANY Person, not just 'this'.
    public boolean sharesFearWith(Person other) {
        return this.secret.equals(other.secret);   // other.secret is legal here
    }
}

// A second top-level class in the same file must be package-private (only ONE public class per file,
// and it must match the file name). Top-level classes can only be public or package-private;
// 'private'/'protected' make sense only for nested classes (class04).
class PersonFormatter {            // internal helper: not part of the package's public API
    static String shout(Person p) {
        return p.name.toUpperCase() + " (aka " + p.nickname + ")";   // default access works: same package
    }
}
