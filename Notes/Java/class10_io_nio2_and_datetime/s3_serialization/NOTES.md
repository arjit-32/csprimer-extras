# Java Serialization & Security Implications

## 1. What is Serialization?
Serialization is the process of converting an in-memory Java object graph into a binary byte stream to:
- Persist it to disk.
- Send it across a network socket to another JVM process.
The reverse process is **Deserialization**.

---

## 2. Key Mechanics

1. **`java.io.Serializable`**: A marker interface (contains no methods). It grants permission for the JVM reflection mechanism to serialize non-static fields.
2. **`serialVersionUID`**: A version identifier for each serializable class. If a class definition changes without updating `serialVersionUID`, deserialization throws `InvalidClassException`.
3. **The `transient` Keyword**: Marks a field as non-serializable. Used for:
   - Sensitive data (passwords, API secrets, credit card numbers).
   - Ephemeral or non-serializable references (threads, open network sockets, database connections).

```java
public class UserSession implements Serializable {
    private static final long serialVersionUID = 1L;
    private String username;
    private transient String password; // Will NOT be serialized! (deserialized as null)
}
```

---

## 3. Modern Best Practice Notice
Native Java serialization has historically been the source of numerous severe remote code execution (RCE) vulnerabilities. In modern enterprise architectures (microservices, REST, gRPC), **JSON (Jackson/Gson), Protocol Buffers, or Records** are heavily preferred over raw Java binary serialization.
