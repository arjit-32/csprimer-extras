package class11_io_nio2_and_datetime.s2_nio2_path_files;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Stream;

/**
 * Nio2Demo — Demonstrates modern Java NIO.2 Path, Files.readString, Files.lines,
 * and directory manipulation.
 */
public class Nio2Demo {

    public static void main(String[] args) throws IOException {
        System.out.println("=== 1. Modern File Creation & Writing ===");
        Path tempDir = Files.createTempDirectory("nio2_demo_");
        tempDir.toFile().deleteOnExit();

        Path sampleFile = tempDir.resolve("application.properties");

        String configContent = """
                server.port=8080
                server.contextPath=/api/v1
                database.pool.size=20
                logging.level.root=INFO
                logging.level.org.springframework=WARN
                """;

        // Modern 1-line file write
        Files.writeString(sampleFile, configContent, StandardOpenOption.CREATE, StandardOpenOption.WRITE);
        System.out.println("Created and wrote file at: " + sampleFile);

        System.out.println("\n=== 2. Modern 1-Line File Reading ===");
        String readBack = Files.readString(sampleFile);
        System.out.println("Read via Files.readString():\n" + readBack.trim());

        System.out.println("=== 3. Streaming File Lines Lazily ===");
        System.out.println("Filtering properties containing 'logging':");
        try (Stream<String> lineStream = Files.lines(sampleFile)) {
            List<String> loggingProps = lineStream
                    .filter(line -> line.startsWith("logging"))
                    .toList();
            loggingProps.forEach(l -> System.out.println("  -> " + l));
        }

        // Clean up
        Files.deleteIfExists(sampleFile);
        Files.deleteIfExists(tempDir);
        System.out.println("\nCleaned up temp directories successfully.");
    }
}
