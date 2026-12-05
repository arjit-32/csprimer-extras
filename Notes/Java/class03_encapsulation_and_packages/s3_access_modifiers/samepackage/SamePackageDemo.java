package class03_encapsulation_and_packages.s3_access_modifiers.samepackage;

public class SamePackageDemo {
    public static void main(String[] args) {
        Person person = new Person();

        // PUBLIC - accessible (YES)
        System.out.println("Name: " + person.name);
        person.introduce();

        System.out.println();

        // DEFAULT - accessible from same package (YES)
        System.out.println("Nickname: " + person.nickname);
        person.greetCasually();

        System.out.println();

        // Package-private helper class is usable here (same package)
        System.out.println(PersonFormatter.shout(person));    // RAHUL (aka Rocky)

        // private is per-class: Person's own method can read another Person's secret
        System.out.println(person.sharesFearWith(new Person())); // true

        // PRIVATE - NOT accessible (compile error if uncommented)
         //System.out.println(person.secret);  // ERROR: secret has private access
         //person.think();                      // ERROR: think() has private access
    }
}
