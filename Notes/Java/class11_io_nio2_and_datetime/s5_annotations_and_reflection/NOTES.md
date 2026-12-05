# Java Annotations & The Reflection API

## 1. What are Annotations?
Annotations are a form of syntactic metadata that can be added to Java code (classes, methods, fields, parameters, packages).
- They provide data about a program that is **not part of the program itself**.
- They have no direct effect on the operation of the code they annotate.
- Used by compilers, build tools, and frameworks (Spring, Hibernate, JUnit, Jackson) to dynamically alter behavior.

---

## 2. Meta-Annotations (Defining Custom Annotations)
To create an annotation, use `@interface` along with meta-annotations:

1. **`@Retention`**: How long the annotation is retained:
   - `SOURCE`: Discarded by the compiler (e.g. `@Override`, `@SuppressWarnings`).
   - `CLASS`: Recorded in the `.class` file, but discarded by the JVM at runtime.
   - **`RUNTIME`**: Retained by the JVM at runtime and readable via **Reflection**!
2. **`@Target`**: Where the annotation can be applied (`ElementType.TYPE`, `METHOD`, `FIELD`, `PARAMETER`).

```java
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface AutoLogged {
    String module() default "CORE";
    int retryCount() default 0;
}
```

---

## 3. Java Reflection (`java.lang.reflect`)
Reflection is the ability of a Java program to inspect and dynamically interact with its own classes, interfaces, fields, and methods at runtime:

```java
// 1. Obtain Class instance
Class<?> clazz = user.getClass();

// 2. Inspect annotations
if (method.isAnnotationPresent(AutoLogged.class)) {
    AutoLogged config = method.getAnnotation(AutoLogged.class);
    System.out.println("Module: " + config.module());
}

// 3. Dynamically invoke methods
Method method = clazz.getDeclaredMethod("calculateBonus", double.class);
Object result = method.invoke(user, 1000.0);

// 4. Access private fields (Bypassing encapsulation)
Field privateField = clazz.getDeclaredField("secretToken");
privateField.setAccessible(true);
String token = (String) privateField.get(user);
```

> **Performance & Architecture Note**:
> Reflection carries performance overhead because it bypasses JIT compiler optimizations. Use it for frameworks and dependency injection, not in time-critical inner computation loops!
