# Exercise: Enterprise Server Log Analyzer & Reporter

## Objective
Design a log processing system that analyzes application event logs from disk using modern NIO.2 streams:
1. **Mock Log Generator**:
   - Write a temporary server access log file containing multiple lines with log levels (`INFO`, `WARN`, `ERROR`).
2. **Log Record Parsing**:
   - Parse each line into a `record LogEntry(String timestamp, String level, String message)`.
3. **Stream Aggregation**:
   - Stream the log file with `Files.lines()`.
   - Count the total number of errors (`ERROR`).
   - Group messages by log level using `Collectors.groupingBy()`.
4. **Report Output**:
   - Write a summary audit report back to disk using `Files.writeString()`.
