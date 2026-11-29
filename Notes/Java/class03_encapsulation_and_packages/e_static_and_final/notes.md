# The `static` and `final` Keywords in Java

## 1. The `static` Keyword (Class-Level Scope)
The `static` keyword binds a member to the **Class itself**, rather than individual object instances:
- **Static Variables**: A single shared memory variable across all instances. Stored in JVM Metaspace/Class data.
- **Static Methods**: Can be invoked directly via `ClassName.method()` without creating an instance. Cannot access `this` or instance variables.
- **Static Blocks**: Run **only once** when the JVM loads the class into memory.
- **Static Imports**: Allows importing static members without qualifying the class name (e.g. `import static java.lang.Math.*;`).

---

## 2. The `final` Keyword (Immutability & Restriction)
The `final` keyword represents **finality / non-modifiability**:
1. **Final Variables**: Value can be assigned only once (constants). Must be initialized during declaration or constructor.
   - Convention for constants: `public static final double PI = 3.14159;`
2. **Final Methods**: Cannot be overridden by subclasses (prevents altering critical behavior).
3. **Final Classes**: Cannot be extended/subclassed (e.g., `java.lang.String`, `java.lang.Integer`). Protects immutability and security.
