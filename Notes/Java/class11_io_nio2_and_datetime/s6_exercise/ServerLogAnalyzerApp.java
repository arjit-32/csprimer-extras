package class11_io_nio2_and_datetime.s6_exercise;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * ServerLogAnalyzerApp — Complete Solution for Class 10 Capstone Exercise.
 */
public class ServerLogAnalyzerApp {

    public record LogEntry(String timestamp, String level, String message) {
        public static LogEntry parse(String line) {
            // Expected format: "2026-11-29 18:00:00 [LEVEL] Message text"
            int openBracket = line.indexOf('[');
            int closeBracket = line.indexOf(']');
            if (openBracket != -1 && closeBracket != -1 && closeBracket > openBracket) {
                String timestamp = line.substring(0, openBracket).trim();
                String level = line.substring(openBracket + 1, closeBracket).trim();
                String message = line.substring(closeBracket + 1).trim();
                return new LogEntry(timestamp, level, message);
            }
            return new LogEntry("UNKNOWN", "INFO", line);
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("=== Enterprise Server Log Analyzer & Reporter ===");

        Path logFile = Files.createTempFile("server_events_", ".log");
        Path reportFile = Files.createTempFile("audit_summary_", ".txt");
        logFile.toFile().deleteOnExit();
        reportFile.toFile().deleteOnExit();

        String rawLogs = """
                2026-11-29 18:01:05 [INFO] Gateway container initialized on port 8080
                2026-11-29 18:01:10 [INFO] Connection pool established to Postgres
                2026-11-29 18:02:15 [WARN] High memory consumption detected: 78%
                2026-11-29 18:03:00 [ERROR] Payment gateway timeout on transaction ORD-901
                2026-11-29 18:03:05 [INFO] Retrying transaction ORD-901
                2026-11-29 18:03:45 [ERROR] Database deadlock detected on table 'accounts'
                2026-11-29 18:04:00 [WARN] Slow query detected: SELECT * FROM audit_logs
                2026-11-29 18:04:30 [ERROR] Null pointer encountered in user profile mapper
                """;

        // Step 1: Write raw log data
        Files.writeString(logFile, rawLogs);
        System.out.println("Generated simulated log file at: " + logFile);

        // Step 2: Stream log file lazily using Files.lines()
        Map<String, Long> countByLevel;
        List<LogEntry> errorEntries;

        try (Stream<String> lines = Files.lines(logFile)) {
            List<LogEntry> parsedEntries = lines
                    .filter(l -> !l.isBlank())
                    .map(LogEntry::parse)
                    .toList();

            countByLevel = parsedEntries.stream()
                    .collect(Collectors.groupingBy(LogEntry::level, Collectors.counting()));

            errorEntries = parsedEntries.stream()
                    .filter(e -> "ERROR".equalsIgnoreCase(e.level()))
                    .toList();
        }

        // Step 3: Print summary to console
        System.out.println("\nLog Level Breakdown:");
        countByLevel.forEach((lvl, count) -> System.out.printf("  %-7s : %d events%n", lvl, count));

        System.out.println("\nCritical Errors Detected (" + errorEntries.size() + "):");
        errorEntries.forEach(e -> System.out.printf("  [%s] %s%n", e.timestamp(), e.message()));

        // Step 4: Write audit summary report back to disk using Files.writeString()
        StringBuilder reportBuilder = new StringBuilder();
        reportBuilder.append("=== AUDIT SUMMARY REPORT ===\n");
        reportBuilder.append("Total Events Processed: ").append(countByLevel.values().stream().mapToLong(Long::longValue).sum()).append("\n");
        reportBuilder.append("Total Critical Errors: ").append(errorEntries.size()).append("\n\n");
        reportBuilder.append("Error Log Details:\n");
        for (LogEntry err : errorEntries) {
            reportBuilder.append("  - ").append(err.timestamp()).append(" : ").append(err.message()).append("\n");
        }

        Files.writeString(reportFile, reportBuilder.toString());
        System.out.println("\nAudit report written to disk at: " + reportFile);
        System.out.println("Report Content:\n" + Files.readString(reportFile));
    }
}
