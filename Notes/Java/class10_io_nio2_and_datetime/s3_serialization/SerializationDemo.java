package class10_io_nio2_and_datetime.s3_serialization;

import java.io.*;

/**
 * SerializationDemo — Demonstrates Java Serializable, transient fields,
 * and ObjectOutputStream / ObjectInputStream.
 */
public class SerializationDemo {

    static class UserSession implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;

        private final String userId;
        private final String role;
        private final transient String sessionSecret; // Will be skipped during serialization!

        public UserSession(String userId, String role, String sessionSecret) {
            this.userId = userId;
            this.role = role;
            this.sessionSecret = sessionSecret;
        }

        @Override
        public String toString() {
            return String.format("UserSession[userId=%s, role=%s, secret=%s]", 
                userId, role, sessionSecret);
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        System.out.println("=== 1. Serializing Java Object to Byte Stream ===");
        UserSession activeSession = new UserSession("USR-9901", "ADMIN", "SuperSecretToken_XYZ123");
        System.out.println("Original in-memory object : " + activeSession);

        ByteArrayOutputStream byteStream = new ByteArrayOutputStream();
        try (ObjectOutputStream out = new ObjectOutputStream(byteStream)) {
            out.writeObject(activeSession);
        }

        byte[] serializedData = byteStream.toByteArray();
        System.out.printf("Serialized payload size   : %d bytes%n", serializedData.length);

        System.out.println("\n=== 2. Deserializing Byte Stream Back to Object ===");
        UserSession restoredSession;
        try (ObjectInputStream in = new ObjectInputStream(new ByteArrayInputStream(serializedData))) {
            restoredSession = (UserSession) in.readObject();
        }

        System.out.println("Restored in-memory object : " + restoredSession);
        System.out.println("Notice: 'sessionSecret' restored as null because it was marked 'transient'!");
    }
}
