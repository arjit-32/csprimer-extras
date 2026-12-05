package class04_inheritance_and_polymorphism.s4_polymorphism;

/** Overloads are chosen at COMPILE time from static types: widening > boxing > varargs. */
public class OverloadResolutionDemo {

    static void log(Object o)  { System.out.println("log(Object)"); }
    static void log(String s)  { System.out.println("log(String)"); }

    static void num(long x)      { System.out.println("num(long)"); }
    static void num(Integer x)   { System.out.println("num(Integer)"); }
    static void num(int... xs)   { System.out.println("num(int...)"); }

    public static void main(String[] args) {
        Object o = "hello";                  // static type Object, runtime type String
        log(o);                              // log(Object)  <- static type wins
        log("hello");                        // log(String)
        log((String) o);                     // log(String)
        log(null);                           // log(String)  <- most specific

        num(5);                              // num(long)    widening beats boxing
        num(Integer.valueOf(5));             // num(Integer) exact match
        num(1, 2);                           // num(int...)  varargs is the last resort
    }
}
