package class03_encapsulation_and_packages.s3_access_modifiers.differentpackage;

import class03_encapsulation_and_packages.s3_access_modifiers.samepackage.Person;

public class DifferentPackageDemo {
    public static void main(String[] args) {
        Person person = new Person();

        // PUBLIC - accessible from different package (YES)
        System.out.println("Name: " + person.name);
        person.introduce();

        System.out.println();

         //DEFAULT - NOT accessible from different package (compile error if uncommented)
//         System.out.println(person.nickname);  // ERROR: nickname is not public; cannot be accessed from outside package
//         person.greetCasually();                // ERROR: greetCasually() is not public; cannot be accessed from outside package

        // PersonFormatter is package-private, so even the CLASS is invisible from here:
        // PersonFormatter.shout(person);   // ERROR: PersonFormatter is not public in samepackage

        // PRIVATE - NOT accessible (compile error if uncommented)
        // System.out.println(person.secret);     // ERROR: secret has private access
        // person.think();                         // ERROR: think() has private access
    }
}
